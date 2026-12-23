package org.videolan.vlc.gui.video

import org.junit.Assert.*
import org.junit.Test

class VideoSeekTest {
    @Test
    fun tapAndHoldUseSeparateIntervals() {
        val forward = VideoSeek(forwardButton = true, rtl = false, tapSeconds = 1, holdSeconds = 100)
        assertTrue(forward.forward)
        assertEquals(1000, forward.deltaMillis(longPress = false))
        assertEquals(100000, forward.deltaMillis(longPress = true))
        val rewind = VideoSeek(forwardButton = false, rtl = false, tapSeconds = 30, holdSeconds = 5)
        assertFalse(rewind.forward)
        assertEquals(-30000, rewind.deltaMillis(false))
        assertEquals(-5000, rewind.deltaMillis(true))
    }

    @Test
    fun rtlLabelsFollowThePhysicalSeekDirection() {
        val left = VideoSeek(forwardButton = true, rtl = true, tapSeconds = 7, holdSeconds = 12)
        val right = VideoSeek(forwardButton = false, rtl = true, tapSeconds = 7, holdSeconds = 12)
        assertFalse(left.forward)
        assertEquals(-7000, left.deltaMillis(false))
        assertTrue(right.forward)
        assertEquals(12000, right.deltaMillis(true))
    }
}
