package com.app.radiotv.remote.response

import com.google.gson.annotations.SerializedName

data class TvAppResponse(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName("tv_stream")
    val tvStream: String,
    @SerializedName("privacy_policy")
    val privacyPolicy: String
)
