package com.app.radiotv.remote

import com.app.radiotv.remote.apiresult.ApiResult
import com.app.radiotv.remote.response.TvAppResponse
import retrofit2.http.GET

interface ApiService {
    @GET("json/tvapp.json")
    suspend fun getStream(): ApiResult<TvAppResponse>
}
