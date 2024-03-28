package com.app.radiotv.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.radiotv.remote.repo.ApiRepository
import com.app.radiotv.remote.response.TvAppResponse
import com.app.radiotv.utils.onError
import com.app.radiotv.utils.onException
import com.app.radiotv.utils.onSuccess
import com.app.radiotv.utils.result.Event
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val apiRepository: ApiRepository,
) : ViewModel() {

    private val _onNewUserList = MutableLiveData<Event<TvAppResponse>>()
    val onNewUserList: LiveData<Event<TvAppResponse>>
        get() = _onNewUserList

    fun getRadioURL() {
        viewModelScope.launch(Dispatchers.IO) {
            apiRepository.getStream()
                .onSuccess { apiResponse ->
                    withContext(Dispatchers.Main) {
                        _onNewUserList.value = Event(apiResponse)
                    }
                }
                .onError { code, message ->
                    withContext(Dispatchers.Main) {
                        handleApiFailure()
                    }
                }.onException {
                    withContext(Dispatchers.Main) {
                        handleApiFailure()
                    }
                }
        }
    }

    private fun handleApiFailure() {

    }
}