package com.app.radiotv

import android.app.Application
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.os.Build
import androidx.annotation.RequiresApi
import com.app.radiotv.utils.NetworkUtil
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class RadioTvApp : Application() {
    private val hasNetworks: MutableList<Network> = mutableListOf()

    @RequiresApi(Build.VERSION_CODES.M)
    override fun onCreate() {
        super.onCreate()
        observeNetwork()
    }

    @RequiresApi(Build.VERSION_CODES.M)
    private fun observeNetwork() {
        val connectivityManager: ConnectivityManager =
            getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val networkRequest = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .addCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
            .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
            .addTransportType(NetworkCapabilities.TRANSPORT_CELLULAR)
            .build()
        connectivityManager.registerNetworkCallback(networkRequest, object :
            ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {

                val networkCapabilities = connectivityManager.getNetworkCapabilities(network)
                if (hasInternet(networkCapabilities)) {
                    checkValidNetworks(true)
                }
            }

            override fun onLost(network: Network) {
                val networkCapabilities = connectivityManager.getNetworkCapabilities(network)
                if (hasInternet(networkCapabilities)) {
                    checkValidNetworks(false)
                }
            }
        })
    }

    private fun checkValidNetworks(isInternet: Boolean) {
        NetworkUtil.isNetworkConnected = isInternet
    }

    @RequiresApi(Build.VERSION_CODES.M)
    private fun hasInternet(networkCapabilities: NetworkCapabilities?): Boolean =
        networkCapabilities != null &&
                (networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                        networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR))
}