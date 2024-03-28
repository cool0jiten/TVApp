package com.app.radiotv.remote.repo

import com.app.radiotv.remote.ApiService
import com.app.radiotv.remote.apiresult.ApiResult
import com.app.radiotv.remote.response.TvAppResponse
import javax.inject.Inject
import javax.inject.Singleton

interface ApiRepository {
    suspend fun getStream(): ApiResult<TvAppResponse>
}

@Singleton
class ApiRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : ApiRepository {
    override suspend fun getStream(): ApiResult<TvAppResponse> =
        apiService.getStream()
}
