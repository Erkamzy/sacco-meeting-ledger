package com.example.sacco.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("sacco-meeting-ledger", "engine ready=$ok ($message)") }
    }
}
