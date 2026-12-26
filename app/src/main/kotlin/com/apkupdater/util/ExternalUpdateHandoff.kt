package com.apkupdater.util

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.FileProvider
import com.apkupdater.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.InputStream

/**
 * Hands a single, existing app update to a user-selected installer.
 * It does not acquire device-owner permissions, install silently, or report installation success.
 * The receiving installer and Android remain responsible for full signature validation.
 */
internal object ExternalUpdateHandoff {
    private const val MIME = "application/vnd.android.package-archive"
    private const val MAX_BYTES = 256L * 1024 * 1024
    private const val CACHE_AGE_MS = 24L * 60 * 60 * 1000

    @Suppress("DEPRECATION")
    suspend fun open(context: Context, packageName: String, stream: InputStream) {
        val pm = context.packageManager
        val flags = if (Build.VERSION.SDK_INT >= 28) {
            PackageManager.GET_SIGNING_CERTIFICATES
        } else PackageManager.GET_SIGNATURES
        val installed = pm.getPackageInfo(packageName, flags)
        val dir = File(context.cacheDir, "external_updates")
        check(dir.isDirectory || dir.mkdirs())
        dir.listFiles()?.filter { it.isFile && System.currentTimeMillis() - it.lastModified() > CACHE_AGE_MS }
            ?.forEach { it.delete() }

        val apk = File.createTempFile("update-", ".apk", dir)
        try {
            apk.outputStream().use { output ->
                var total = 0L
                val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                while (true) {
                    val count = stream.read(buffer)
                    if (count < 0) break
                    total += count
                    require(total <= MAX_BYTES) { "APK exceeds the local handoff size limit" }
                    output.write(buffer, 0, count)
                }
                require(total > 0)
            }
            val candidate = pm.getPackageArchiveInfo(apk.absolutePath, flags)
                ?: error("Not a readable standalone APK")
            require(candidate.packageName == packageName) { "Package mismatch" }
            require(version(candidate) > version(installed)) { "Not an upgrade" }
            val oldSigners = signers(installed)
            require(oldSigners.isNotEmpty() && oldSigners == signers(candidate)) { "Signer mismatch" }

            val uri = FileProvider.getUriForFile(context, "${context.packageName}.externalinstaller", apk)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, MIME)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                clipData = ClipData.newRawUri("APK update", uri)
            }
            val chooser = Intent.createChooser(intent, context.getString(R.string.external_install)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            withContext(Dispatchers.Main) { context.startActivity(chooser) }
        } catch (failure: Exception) {
            apk.delete()
            throw failure
        }
    }

    @Suppress("DEPRECATION")
    private fun version(info: PackageInfo): Long =
        if (Build.VERSION.SDK_INT >= 28) info.longVersionCode else info.versionCode.toLong()

    @Suppress("DEPRECATION")
    private fun signers(info: PackageInfo): Set<String> =
        (if (Build.VERSION.SDK_INT >= 28) info.signingInfo?.apkContentsSigners
        else info.signatures)?.map { it.toCharsString() }?.toSet().orEmpty()
}
