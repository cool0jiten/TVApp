package com.app.radiotv

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.viewModels
import androidx.fragment.app.FragmentActivity
import com.app.radiotv.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Loads [MainFragment].
 */
@AndroidEntryPoint
class MainActivity : FragmentActivity() {
    private val mainViewModel: MainViewModel by viewModels()
    private val mHandler = Handler(Looper.myLooper()!!)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        mainViewModel.onNewUserList.observe(this) {
            val movie = Movie(
                1, getString(R.string.app_name), it.peekContent().privacyPolicy,
                it.peekContent().tvStream
            )
            val intent = Intent(this, PlaybackActivity::class.java)
            intent.putExtra(MOVIE, movie)
            startActivity(intent)
            finish()
        }
        mHandler.postDelayed({
            mainViewModel.getRadioURL()
        }, DELAY_TIME)
    }

    companion object {
        const val DELAY_TIME = 2000L
        const val MOVIE = "Movie"
    }
}