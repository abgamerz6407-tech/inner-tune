package com.abgamerz.innertune.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import timber.log.Timber

class PlaybackService : Service() {
    private var exoPlayer: ExoPlayer? = null

    override fun onCreate() {
        super.onCreate()
        initializePlayer()
    }

    private fun initializePlayer() {
        exoPlayer = ExoPlayer.Builder(this).build().apply {
            shuffleModeEnabled = true // Enable shuffle mode by default
        }
        Timber.d("ExoPlayer initialized with shuffle mode enabled")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onDestroy() {
        super.onDestroy()
        exoPlayer?.release()
    }

    fun playSong(songUrl: String) {
        exoPlayer?.let {
            val mediaItem = MediaItem.fromUri(songUrl)
            it.setMediaItem(mediaItem)
            it.prepare()
            it.play()
        }
    }

    fun pause() {
        exoPlayer?.pause()
    }

    fun resume() {
        exoPlayer?.play()
    }

    fun toggleShuffle() {
        exoPlayer?.let {
            it.shuffleModeEnabled = !it.shuffleModeEnabled
        }
    }
}
