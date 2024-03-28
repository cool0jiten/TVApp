package com.app.radiotv.utils

import kotlin.properties.Delegates

object NetworkUtil {
    var isNetworkConnected by Delegates.observable(false) { _, _, newValue ->
    }
}
