package com.bizdisp.tvhub

import android.app.Application
import com.bizdisp.tvhub.data.Repository
import com.bizdisp.tvhub.ui.LogoLoader

class TvHubApp : Application() {
    lateinit var repo: Repository; private set
    lateinit var logos: LogoLoader; private set

    override fun onCreate() {
        super.onCreate()
        repo = Repository(this)
        logos = LogoLoader(this)
        repo.load()
    }
}
