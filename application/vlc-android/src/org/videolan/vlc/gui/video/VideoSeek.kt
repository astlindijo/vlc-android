package org.videolan.vlc.gui.video

/** The button chain mirrors in RTL, but the playback timeline stays left to right. */
internal class VideoSeek(forwardButton: Boolean, rtl: Boolean, val tapSeconds: Int, val holdSeconds: Int) {
    val forward = forwardButton != rtl

    fun deltaMillis(longPress: Boolean): Int {
        val seconds = if (longPress) holdSeconds else tapSeconds
        return seconds * if (forward) 1000 else -1000
    }
}
