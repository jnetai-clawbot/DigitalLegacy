package com.jnetai.digitallegacy

import android.app.Application
import com.jnetai.digitallegacy.data.LegacyDatabase

class LegacyApp : Application() {
    val database by lazy { LegacyDatabase.getInstance(this) }
}