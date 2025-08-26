package com.ekropotin.jetbrainsquickmark

import com.intellij.execution.configurations.GeneralCommandLine
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.platform.lsp.api.LspServerSupportProvider
import com.intellij.platform.lsp.api.ProjectWideLspServerDescriptor

object QuickMarkConstants {
    val SUPPORTED_MARKDOWN_EXTENSIONS = setOf("md", "markdown", "mdown", "mkd", "mkdn")
}

class QuickMarkLspServerSupportProvider : LspServerSupportProvider {
    override fun fileOpened(project: Project, file: VirtualFile, serverStarter: LspServerSupportProvider.LspServerStarter) {
        if (isMarkdownFile(file)) {
            serverStarter.ensureServerStarted(QuickMarkLspServerDescriptor(project))
        }
    }

    private fun isMarkdownFile(file: VirtualFile): Boolean {
        val extension = file.extension?.lowercase()
        return extension in QuickMarkConstants.SUPPORTED_MARKDOWN_EXTENSIONS
    }
}

class QuickMarkLspServerDescriptor(project: Project) : ProjectWideLspServerDescriptor(project, "QuickMark") {
    override fun isSupportedFile(file: VirtualFile): Boolean {
        val extension = file.extension?.lowercase()
        return extension in QuickMarkConstants.SUPPORTED_MARKDOWN_EXTENSIONS
    }

    override fun createCommandLine(): GeneralCommandLine {
        val serverPath = findQuickMarkServerPath()
        return GeneralCommandLine(serverPath)
    }

    private fun findQuickMarkServerPath(): String {
        return QuickMarkServerUtil.findQuickMarkServerPath() ?: run {
            QuickMarkServerUtil.showServerNotFoundNotification()
            "quickmark-server" // Fallback
        }
    }
}