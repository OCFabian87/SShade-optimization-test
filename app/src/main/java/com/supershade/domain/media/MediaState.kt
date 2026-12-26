package com.supershade.domain.media

import android.app.PendingIntent
import android.graphics.Bitmap

data class MediaState(
    val title: String,
    val artist: String,
    val album: String = "",
    val albumArt: Bitmap?,
    val isPlaying: Boolean,
    val packageName: String,
    val duration: Long = 0L,
    val position: Long = 0L,
    val isRecording: Boolean = false,
    val customPlayPauseAction: (() -> Unit)? = null,
    val customStopAction: (() -> Unit)? = null,
    /** The media app's own "open player" intent, if it provides one. */
    val openIntent: PendingIntent? = null,
)
