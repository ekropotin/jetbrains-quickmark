package com.ekropotin.jetbrainsquickmark

import com.intellij.notification.Notification
import com.intellij.notification.NotificationType
import com.intellij.notification.Notifications
import com.intellij.openapi.diagnostic.logger
import java.io.File
import java.io.IOException
import java.nio.file.Files
import java.nio.file.StandardCopyOption

object QuickMarkServerUtil {
    private val LOG = logger<QuickMarkServerUtil>()

    fun findQuickMarkServerPath(): String? {
        val settings = QuickMarkSettings.getInstance()

        // First, check if user has configured a custom path
        settings.serverPath?.let { customPath ->
            if (isValidServerPath(customPath)) {
                return customPath
            }
        }

        // Second, try to extract and use bundled binary
        extractBundledBinary()?.let { bundledPath ->
            if (isValidServerPath(bundledPath)) {
                LOG.info("Using bundled quickmark-server at: $bundledPath")
                return bundledPath
            }
        }

        return null
    }

    private fun extractBundledBinary(): String? {
        return try {
            val binaryName = getBinaryName() ?: return null
            val resourcePath = "/bin/$binaryName"

            // Check if resource exists
            val resourceStream = QuickMarkServerUtil::class.java.getResourceAsStream(resourcePath)
                ?: return null

            // Create temp directory for extracted binary
            val tempDir = System.getProperty("java.io.tmpdir")
            val extractedBinary = File(tempDir, binaryName)

            // Extract binary to temp location
            resourceStream.use { input ->
                Files.copy(input, extractedBinary.toPath(), StandardCopyOption.REPLACE_EXISTING)
            }

            // Make executable
            extractedBinary.setExecutable(true)

            LOG.info("Extracted bundled quickmark-server to: ${extractedBinary.absolutePath}")
            extractedBinary.absolutePath

        } catch (e: Exception) {
            LOG.warn("Failed to extract bundled quickmark-server binary", e)
            null
        }
    }

    private fun getBinaryName(): String? {
        val osName = System.getProperty("os.name").lowercase()
        val osArch = System.getProperty("os.arch").lowercase()

        return when {
            // Windows
            osName.contains("windows") && osArch.contains("amd64") -> "quickmark-server-x86_64-pc-windows-msvc.exe"
            osName.contains("windows") && osArch.contains("x86") -> "quickmark-server-i686-pc-windows-msvc.exe"

            // macOS
            osName.contains("mac") && osArch.contains("aarch64") -> "quickmark-server-aarch64-apple-darwin"
            osName.contains("mac") && osArch.contains("x86_64") -> "quickmark-server-x86_64-apple-darwin"

            // Linux
            osName.contains("linux") && osArch.contains("aarch64") -> "quickmark-server-aarch64-unknown-linux-gnu"
            osName.contains("linux") && osArch.contains("amd64") -> "quickmark-server-x86_64-unknown-linux-gnu"
            osName.contains("linux") && osArch.contains("x86_64") -> "quickmark-server-x86_64-unknown-linux-gnu"

            else -> null
        }
    }

    private fun isValidServerPath(path: String): Boolean {
        return try {
            val file = File(path)
            file.exists() && file.canExecute()
        } catch (e: Exception) {
            false
        }
    }

    private fun isCommandInPath(command: String): Boolean {
        return try {
            val process = ProcessBuilder("which", command).start()
            process.waitFor() == 0
        } catch (e: IOException) {
            false
        } catch (e: InterruptedException) {
            false
        }
    }

    fun showServerNotFoundNotification() {
        val binaryName = getBinaryName()
        val osName = System.getProperty("os.name")
        val osArch = System.getProperty("os.arch")

        val message = if (binaryName == null) {
            "QuickMark Server not available for your platform ($osName-$osArch).<br/>" +
                    "Please install it manually via:<br/>" +
                    "• <code>cargo install quickmark-server</code><br/>" +
                    "• <code>brew install quickmark-cli</code><br/>" +
                    "• Or build from source"
        } else {
            "Could not extract bundled quickmark-server or find it installed.<br/>" +
                    "Please install it manually via:<br/>" +
                    "• <code>cargo install quickmark-server</code><br/>" +
                    "• <code>brew install quickmark-cli</code><br/>" +
                    "• Or build from source"
        }

        val notification = Notification(
            "QuickMark",
            "QuickMark Server Not Found",
            message,
            NotificationType.WARNING
        )
        Notifications.Bus.notify(notification)
    }

    fun validateServerInstallation(): Boolean {
        val serverPath = findQuickMarkServerPath()
        if (serverPath == null) {
            showServerNotFoundNotification()
            return false
        }
        return true
    }
}
