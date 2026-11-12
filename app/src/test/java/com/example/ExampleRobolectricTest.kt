package com.example

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.media.AudioManager
import androidx.test.core.app.ApplicationProvider
import com.example.audio.VolumeManager
import com.example.resident.ResidentMode
import com.example.resident.ResidentSliderDrawer
import com.example.resident.ResidentWorld
import com.example.widget.ResidentVolumeWidgetProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Resident Volume", appName)
    }

    @Test
    fun `resident world initializes modes and renders exact lattice node frames`() {
        val world = ResidentWorld(initialVolume = 0)
        assertEquals(ResidentWorld.BW, world.bitmap.width)
        assertEquals(ResidentWorld.BH, world.bitmap.height)
        assertEquals(ResidentMode.SLEEP, world.currentMode)

        world.warmupTo(25)
        assertEquals(ResidentMode.READ, world.currentMode)

        world.warmupTo(50)
        assertEquals(ResidentMode.TAP, world.currentMode)

        world.warmupTo(80)
        assertEquals(ResidentMode.DANCE, world.currentMode)

        world.warmupTo(100)
        assertEquals(ResidentMode.WILD, world.currentMode)

        world.stepFrame(0.016f)
        world.stepFrame(0.033f)
        assertNotNull(world.bitmap)
    }

    @Test
    fun `volume manager preserves all 100 steps without snapping to coarse hardware steps`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val manager = VolumeManager(context)

        // Set arbitrary non-multiple of hardware 15 steps (e.g. 42%, 1%, 99%)
        manager.setVolumePercent(42)
        assertEquals(42, manager.volumeState.value.percent)
        manager.refreshCurrentVolume()
        assertEquals(42, manager.volumeState.value.percent)

        manager.stepVolumePercent(5)
        assertEquals(47, manager.volumeState.value.percent)

        manager.stepVolumePercent(-5)
        assertEquals(42, manager.volumeState.value.percent)

        manager.setVolumePercent(1)
        manager.refreshCurrentVolume()
        assertEquals(1, manager.volumeState.value.percent)

        manager.setVolumePercent(0)
        manager.refreshCurrentVolume()
        assertEquals(0, manager.volumeState.value.percent)
    }

    @Test
    fun `slider drawer maps full 0 to 100 range and renders slider and glossy bubbles`() {
        val world = ResidentWorld(50)
        val sliderBmp = ResidentSliderDrawer.renderSliderBitmap(world, 480, 156)
        assertEquals(480, sliderBmp.width)
        assertEquals(156, sliderBmp.height)

        val minusBubble = ResidentSliderDrawer.renderGlossyBubbleBitmap(isPlus = false, sizePx = 112)
        val plusBubble = ResidentSliderDrawer.renderGlossyBubbleBitmap(isPlus = true, sizePx = 112)
        assertEquals(112, minusBubble.width)
        assertEquals(112, plusBubble.width)

        val leftPct = ResidentSliderDrawer.percentFromX(0f, 480f, 156f)
        val midPct = ResidentSliderDrawer.percentFromX(240f, 480f, 156f)
        val rightPct = ResidentSliderDrawer.percentFromX(480f, 480f, 156f)
        assertEquals(0, leftPct)
        assertTrue(midPct in 48..52)
        assertEquals(100, rightPct)
    }

    @Test
    fun `widget receiver handles plus or minus 5 and direct point set actions`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        VolumeManager.setExactPercent(context, 40, AudioManager.STREAM_MUSIC)

        val receiver = ResidentVolumeWidgetProvider()
        receiver.onReceive(context, Intent(ResidentVolumeWidgetProvider.ACTION_VOL_UP))
        assertEquals(45, VolumeManager.getExactPercent(context, AudioManager.STREAM_MUSIC))

        receiver.onReceive(context, Intent(ResidentVolumeWidgetProvider.ACTION_VOL_DOWN))
        assertEquals(40, VolumeManager.getExactPercent(context, AudioManager.STREAM_MUSIC))

        receiver.onReceive(
            context,
            Intent(ResidentVolumeWidgetProvider.ACTION_SET_POINT).apply {
                putExtra(ResidentVolumeWidgetProvider.EXTRA_PERCENT, 73)
            }
        )
        assertEquals(73, VolumeManager.getExactPercent(context, AudioManager.STREAM_MUSIC))

        // Register real widget instance in ShadowAppWidgetManager so layout inflation and updateAppWidget run end-to-end
        org.robolectric.Shadows.shadowOf(context.packageManager)
            .setSystemFeature(android.content.pm.PackageManager.FEATURE_APP_WIDGETS, true)
        val mgr = AppWidgetManager.getInstance(context)!!
        val widgetId = org.robolectric.Shadows.shadowOf(mgr).createWidget(
            ResidentVolumeWidgetProvider::class.java,
            R.layout.widget_resident_volume
        )
        receiver.onUpdate(context, mgr, intArrayOf(widgetId))
        val view = org.robolectric.Shadows.shadowOf(mgr).getViewFor(widgetId)
        assertNotNull(view.findViewById(R.id.widget_btn_down))
        assertNotNull(view.findViewById(R.id.widget_btn_up))
        assertNotNull(view.findViewById(R.id.widget_slider_image))
        assertNotNull(view.findViewById(R.id.widget_slice_25))
    }

    @Test
    fun `lost woods audio resource exists and render cache reuses bitmap cleanly`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val afd = context.resources.openRawResourceFd(R.raw.lost_woods)
        assertNotNull(afd)
        assertTrue(afd.length > 100_000L)
        afd.close()

        val world = ResidentWorld(72)
        val cache = ResidentSliderDrawer.RenderCache()
        val bmp = android.graphics.Bitmap.createBitmap(480, 156, android.graphics.Bitmap.Config.ARGB_8888)
        ResidentSliderDrawer.renderSliderIntoBitmap(world, bmp, cache)
        world.stepFrame(0.033f)
        ResidentSliderDrawer.renderSliderIntoBitmap(world, bmp, cache)
        assertEquals(480, bmp.width)
        assertEquals(156, bmp.height)
    }
}
