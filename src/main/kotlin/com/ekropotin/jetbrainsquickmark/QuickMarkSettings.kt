package com.ekropotin.jetbrainsquickmark

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.*

@Service(Service.Level.APP)
@State(
    name = "QuickMarkSettings",
    storages = [Storage("quickmark.xml")]
)
class QuickMarkSettings : PersistentStateComponent<QuickMarkSettings.State> {
    
    companion object {
        fun getInstance(): QuickMarkSettings = ApplicationManager.getApplication().getService(QuickMarkSettings::class.java)
    }

    class State {
        var enabled: Boolean = true
        var serverPath: String? = null
        var configPath: String? = null
    }

    private var myState = State()

    override fun getState(): State = myState

    override fun loadState(state: State) {
        myState = state
    }

    var enabled: Boolean
        get() = myState.enabled
        set(value) {
            myState.enabled = value
        }

    var serverPath: String?
        get() = myState.serverPath
        set(value) {
            myState.serverPath = value
        }

    var configPath: String?
        get() = myState.configPath
        set(value) {
            myState.configPath = value
        }
}