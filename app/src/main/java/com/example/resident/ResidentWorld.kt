package com.example.resident

import android.graphics.Bitmap
import com.example.resident.ResidentPalette.M_ART_FR
import com.example.resident.ResidentPalette.M_ART_FR_HI
import com.example.resident.ResidentPalette.M_ART_M1
import com.example.resident.ResidentPalette.M_ART_M2
import com.example.resident.ResidentPalette.M_ART_MAT
import com.example.resident.ResidentPalette.M_ART_SEA
import com.example.resident.ResidentPalette.M_ART_SKY
import com.example.resident.ResidentPalette.M_ART_SKY2
import com.example.resident.ResidentPalette.M_ART_SUN
import com.example.resident.ResidentPalette.M_BAFFLE
import com.example.resident.ResidentPalette.M_BALL
import com.example.resident.ResidentPalette.M_BALL_D
import com.example.resident.ResidentPalette.M_BALL_HI
import com.example.resident.ResidentPalette.M_BK_A
import com.example.resident.ResidentPalette.M_BK_C
import com.example.resident.ResidentPalette.M_BK_D
import com.example.resident.ResidentPalette.M_BK_G
import com.example.resident.ResidentPalette.M_BK_HI
import com.example.resident.ResidentPalette.M_BK_K
import com.example.resident.ResidentPalette.M_BK_P
import com.example.resident.ResidentPalette.M_BK_S
import com.example.resident.ResidentPalette.M_BK_T
import com.example.resident.ResidentPalette.M_BK_U
import com.example.resident.ResidentPalette.M_BLANKET
import com.example.resident.ResidentPalette.M_BLANKET_D
import com.example.resident.ResidentPalette.M_BLANKET_HI
import com.example.resident.ResidentPalette.M_BLD
import com.example.resident.ResidentPalette.M_BLD_F
import com.example.resident.ResidentPalette.M_BLD_W
import com.example.resident.ResidentPalette.M_BRICK
import com.example.resident.ResidentPalette.M_BRICK_LT
import com.example.resident.ResidentPalette.M_BUBBLE
import com.example.resident.ResidentPalette.M_BULB
import com.example.resident.ResidentPalette.M_BURST
import com.example.resident.ResidentPalette.M_CAP
import com.example.resident.ResidentPalette.M_CHEEK
import com.example.resident.ResidentPalette.M_CONE
import com.example.resident.ResidentPalette.M_CONE_D
import com.example.resident.ResidentPalette.M_CONE_HI
import com.example.resident.ResidentPalette.M_CURTAIN
import com.example.resident.ResidentPalette.M_CURTAIN_D
import com.example.resident.ResidentPalette.M_CURTAIN_HI
import com.example.resident.ResidentPalette.M_CUT
import com.example.resident.ResidentPalette.M_DON
import com.example.resident.ResidentPalette.M_DOT_A
import com.example.resident.ResidentPalette.M_DOT_C
import com.example.resident.ResidentPalette.M_DOT_P
import com.example.resident.ResidentPalette.M_DOT_T
import com.example.resident.ResidentPalette.M_DUST
import com.example.resident.ResidentPalette.M_EYE
import com.example.resident.ResidentPalette.M_FLOOR
import com.example.resident.ResidentPalette.M_FLOOR_D
import com.example.resident.ResidentPalette.M_FLOOR_LT
import com.example.resident.ResidentPalette.M_FRAME_SH
import com.example.resident.ResidentPalette.M_HAIR
import com.example.resident.ResidentPalette.M_HAIR_HI
import com.example.resident.ResidentPalette.M_LEAF
import com.example.resident.ResidentPalette.M_LEAF_D
import com.example.resident.ResidentPalette.M_LEAF_HI
import com.example.resident.ResidentPalette.M_LED_A
import com.example.resident.ResidentPalette.M_LED_G
import com.example.resident.ResidentPalette.M_LED_OFF
import com.example.resident.ResidentPalette.M_LED_R
import com.example.resident.ResidentPalette.M_METAL
import com.example.resident.ResidentPalette.M_METAL_HI
import com.example.resident.ResidentPalette.M_MOON
import com.example.resident.ResidentPalette.M_MOON_D
import com.example.resident.ResidentPalette.M_MOON_EYE
import com.example.resident.ResidentPalette.M_MOON_HAIR
import com.example.resident.ResidentPalette.M_MOON_SKIN
import com.example.resident.ResidentPalette.M_MOON_SKIN_D
import com.example.resident.ResidentPalette.M_MOTE
import com.example.resident.ResidentPalette.M_MOUTH
import com.example.resident.ResidentPalette.M_NB_BED
import com.example.resident.ResidentPalette.M_NB_BED_HI
import com.example.resident.ResidentPalette.M_NB_FLOOR
import com.example.resident.ResidentPalette.M_NB_HAIR
import com.example.resident.ResidentPalette.M_NB_LAMP
import com.example.resident.ResidentPalette.M_NB_PANTS
import com.example.resident.ResidentPalette.M_NB_PANTS_D
import com.example.resident.ResidentPalette.M_NB_SHEET
import com.example.resident.ResidentPalette.M_NB_SHIRT
import com.example.resident.ResidentPalette.M_NB_SHIRT_D
import com.example.resident.ResidentPalette.M_NB_SHOE
import com.example.resident.ResidentPalette.M_NB_SKIN
import com.example.resident.ResidentPalette.M_NB_SKIN_D
import com.example.resident.ResidentPalette.M_NB_STRIPE
import com.example.resident.ResidentPalette.M_NB_TRIM
import com.example.resident.ResidentPalette.M_NB_WALL
import com.example.resident.ResidentPalette.M_NB_WALL_D
import com.example.resident.ResidentPalette.M_OUTLINE
import com.example.resident.ResidentPalette.M_PANTS
import com.example.resident.ResidentPalette.M_PANTS_D
import com.example.resident.ResidentPalette.M_PHONE
import com.example.resident.ResidentPalette.M_PHONE_D
import com.example.resident.ResidentPalette.M_PILLOW
import com.example.resident.ResidentPalette.M_PILLOW_D
import com.example.resident.ResidentPalette.M_POLE
import com.example.resident.ResidentPalette.M_POLE_HI
import com.example.resident.ResidentPalette.M_POT
import com.example.resident.ResidentPalette.M_POT_D
import com.example.resident.ResidentPalette.M_POT_HI
import com.example.resident.ResidentPalette.M_RING
import com.example.resident.ResidentPalette.M_RUG
import com.example.resident.ResidentPalette.M_RUG_D
import com.example.resident.ResidentPalette.M_RUG_LT
import com.example.resident.ResidentPalette.M_SHADE
import com.example.resident.ResidentPalette.M_SHADE_D
import com.example.resident.ResidentPalette.M_SHADE_HOT
import com.example.resident.ResidentPalette.M_SHADE_ON
import com.example.resident.ResidentPalette.M_SHADE_RIM
import com.example.resident.ResidentPalette.M_SHIRT
import com.example.resident.ResidentPalette.M_SHIRT_D
import com.example.resident.ResidentPalette.M_SHOE
import com.example.resident.ResidentPalette.M_SKIN
import com.example.resident.ResidentPalette.M_SKIN_D
import com.example.resident.ResidentPalette.M_SKY0
import com.example.resident.ResidentPalette.M_SKY1
import com.example.resident.ResidentPalette.M_SKY2
import com.example.resident.ResidentPalette.M_SLAB
import com.example.resident.ResidentPalette.M_SLAB_LT
import com.example.resident.ResidentPalette.M_SOFA
import com.example.resident.ResidentPalette.M_SOFA_D
import com.example.resident.ResidentPalette.M_SOFA_HI
import com.example.resident.ResidentPalette.M_SOIL
import com.example.resident.ResidentPalette.M_STAR
import com.example.resident.ResidentPalette.M_STAR_D
import com.example.resident.ResidentPalette.M_STEM
import com.example.resident.ResidentPalette.M_STRIPE
import com.example.resident.ResidentPalette.M_SWEAT
import com.example.resident.ResidentPalette.M_TRIM
import com.example.resident.ResidentPalette.M_TRIM_D
import com.example.resident.ResidentPalette.M_WALL
import com.example.resident.ResidentPalette.M_WALL_D
import com.example.resident.ResidentPalette.M_WALL_HI
import com.example.resident.ResidentPalette.M_WAVE
import com.example.resident.ResidentPalette.M_WAVE_D
import com.example.resident.ResidentPalette.M_WAVE_HI
import com.example.resident.ResidentPalette.M_WIRE
import com.example.resident.ResidentPalette.M_WOOD
import com.example.resident.ResidentPalette.M_WOOD_D
import com.example.resident.ResidentPalette.M_WOOD_DD
import com.example.resident.ResidentPalette.M_WOOD_HI
import com.example.resident.ResidentPalette.M_WOOD_LT
import com.example.resident.ResidentPalette.M_ZEE
import com.example.resident.ResidentPalette.bayerAt
import com.example.resident.ResidentPalette.glowOf
import com.example.resident.ResidentPalette.litTable
import com.example.resident.ResidentPalette.paletteArgb
import com.example.resident.ResidentPalette.tintTable
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sign
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.random.Random

/**
 * Exact 1:1 port of @Lattice_Node's `slider-resident` world simulation,
 * pixel-art renderer, Bayer-dithered lighting, bloom glow, and lens spring physics.
 */
class ResidentWorld(initialVolume: Int = 50) {

    companion object {
        const val CORE_W = 240
        const val CORE_H = 72
        const val MARGIN = 12
        const val BW = CORE_W + MARGIN * 2 // 264
        const val BH = CORE_H // 72
        const val OX = MARGIN // 12
        const val OY = 0

        const val BPM = 108f
        const val READ_TO = 30
        const val TAP_TO = 62
        const val MAX_FROM = 98

        const val WALL_X = 206
        const val LAMP_X = 146
        const val LAMP_Y = 21
        const val SOFA_X = 122f
        const val DANCE_X = 174f
        const val TIDY_X = 176f
        const val FLOOR_Y = 58
        const val SPK_X = 45
        const val SPK_Y = 42
        const val FRAME_X = 163
        const val FRAME_Y = 10
        const val FRAME_W = 20
        const val FRAME_H = 16
        const val BALL_X = 186

        const val GRID_W = 66
        const val GRID_H = 18

        private val GLYPH_DO = arrayOf(
            "..XX....X.X", "..XX...X.X.", "..XX.......", "..XXXX.....", "..XX.XXXX..",
            "..XX...XXX.", "..XX.....X.", "..XX.......", "..XX.......", "..XX.......", "..XX......."
        )
        private val GLYPH_N = arrayOf(
            "...........", "XX.........", "XXXX.......", "..XX.....XX", "........XX.",
            ".......XX..", "......XX...", "....XXX....", "XXXXX......", "XXX........", "..........."
        )
        private val GLYPH_MARK = arrayOf("XX", "XX", "XX", "XX", "..", "XX")
        private val SPARKS = arrayOf(
            intArrayOf(-2, -3), intArrayOf(-3, -1), intArrayOf(-3, 1),
            intArrayOf(-2, 3), intArrayOf(0, -4), intArrayOf(0, 4), intArrayOf(-5, 0)
        )
        private val GLYPH_Z = arrayOf("XXXXX", "...X.", "..X..", ".X...", "XXXXX")
        private val GLYPH_Z_SMALL = arrayOf("XXXX", "..X.", ".X..", "XXXX")
        private val SPK_SCREW_X = intArrayOf(-10, 10, -10, 10)
        private val SPK_SCREW_Y = intArrayOf(-10, -10, 11, 11)
        private val PARTY_FIXTURE_X = intArrayOf(90, 130, 172)
        private val KNOCK_Y = intArrayOf(5, 13, 21)

        private val HEAD_ROWS = arrayOf(
            "....HHHHH...",
            "..HHHhhHHH..",
            ".HHHhHHHHHH.",
            ".HHHHHHHSHHS",
            ".HHHHSSSSSSS",
            ".HHHSSSS1S1S",
            ".HHHSSSS2S2S",
            ".HHSSSSCSSSC",
            "..HSSSSSS3SS",
            "...SSSSSS4S."
        )

        private val SLEEP_FACE_ROWS = arrayOf(
            "...HHHHHH...",
            "..HHHHHHHH..",
            ".HHHHHHHHHH.",
            ".HHHSHHSHHH.",
            ".HSSSSSSSSH.",
            ".HEEESSEEEH.",
            ".HSSSSSSSSH.",
            ".HCSSSSSSCH.",
            "..SSSSMSSS..",
            "...SSSSSS..."
        )

        private data class Cell(val x: Int, val y: Int, val ch: Char)

        private fun cellsOf(rows: Array<String>): List<Cell> {
            val list = ArrayList<Cell>()
            rows.forEachIndexed { j, row ->
                for (i in row.indices) {
                    val ch = row[i]
                    if (ch != '.') list.add(Cell(i, j, ch))
                }
            }
            return list
        }

        private val HEAD_CELLS = cellsOf(HEAD_ROWS)
        private val SLEEP_FACE = cellsOf(SLEEP_FACE_ROWS)
        private val G_DO = cellsOf(GLYPH_DO)
        private val G_N = cellsOf(GLYPH_N)
        private val G_MARK = cellsOf(GLYPH_MARK)
        private val G_Z = cellsOf(GLYPH_Z)
        private val G_Z_SMALL = cellsOf(GLYPH_Z_SMALL)

        private val LEAVES = arrayOf(
            floatArrayOf(1f, 3.0f, 13f, 5f, 6f),
            floatArrayOf(2f, 0.12f, 14f, 5.2f, 7f),
            floatArrayOf(6f, 2.6f, 13f, 5.4f, 7f),
            floatArrayOf(8f, 0.42f, 14f, 5.4f, 7f),
            floatArrayOf(12f, 2.92f, 12f, 5f, 6f),
            floatArrayOf(14f, 0.16f, 12f, 4.8f, 6f),
            floatArrayOf(17f, 2.32f, 13f, 5.2f, 6f),
            floatArrayOf(20f, 0.72f, 13f, 5f, 6f),
            floatArrayOf(23f, 2.8f, 10f, 4.4f, 5f),
            floatArrayOf(25f, 0.3f, 10f, 4.2f, 5f),
            floatArrayOf(27f, 2.0f, 10f, 4.4f, 4f),
            floatArrayOf(29f, 1.1f, 10f, 4.4f, 3f),
            floatArrayOf(30f, 1.58f, 9f, 3.8f, 2f)
        )
    }

    val bitmap: Bitmap = Bitmap.createBitmap(BW, BH, Bitmap.Config.ARGB_8888)

    private val size = BW * BH
    private val matBuf = IntArray(size)
    private val baseBuf = IntArray(size)
    private val tintBuf = IntArray(size)
    private val thrBuf = FloatArray(size)
    private val pixels = IntArray(size)

    private val ceilMap = FloatArray(size)
    private val lampMap = FloatArray(size)
    private val moonMap = FloatArray(size)
    private val nextMap = FloatArray(size)
    private val gridOf = IntArray(size)

    private val glowRaw = FloatArray(GRID_W * GRID_H * 3)
    private val glowNearBuf = FloatArray(GRID_W * GRID_H * 3)
    private val glowFarBuf = FloatArray(GRID_W * GRID_H * 3)
    private val glowTemp = FloatArray(GRID_W * GRID_H * 3)
    private val emitScale: Float

    private val art = IntArray(FRAME_W * FRAME_H)

    private data class Book(val x: Int, val w: Int, val h: Int, val y: Int, val m: Int, val band: Boolean, val id: Int)
    private val books = ArrayList<Book>()
    private val fallBook: Book

    private data class Star(val x: Int, val y: Int, val s: Float)
    private data class LightWin(val x: Int, val y: Int, val thr: Float)
    private data class DiscoDot(val lon: Float, val lat: Float, val m: Int, val big: Boolean)
    private val stars = ArrayList<Star>()
    private val lights = ArrayList<LightWin>()
    private val dots = ArrayList<DiscoDot>()

    private data class Wave(var r: Float, var p: Float)
    private data class Particle(var x: Float, var y: Float, var vx: Float, var vy: Float, var life: Float, val m: Int, val g: Float)
    private data class DonGlyph(val x: Int, val y: Int, var life: Float)
    private data class Zee(var x: Float, var y: Float, var life: Float)

    private val waves = ArrayList<Wave>()
    private val particles = ArrayList<Particle>()
    private val dons = ArrayList<DonGlyph>()
    private val zees = ArrayList<Zee>()

    private class FrameState {
        var a = 0f
        var av = 0f
        var rest = 0f
    }

    private class ActorState {
        var x = SOFA_X
        var mode = "read"
        var next = "read"
        var goal = SOFA_X
        var tween = 1f
        var from: FloatArray? = null
        var step = 0f
        var startle = 0f
        var tidy = 0f
        var facing = 1f
        var page = 0f
        var pageT = 0f
        var blink = 0f
        var nextBlink = 2f
    }

    private class NeighborState {
        var mode = "bed"
        var hit = 0f
        var light = 0f
    }

    private class KnockState {
        var wait = 1.2f
        var left = 0
        var gap = 0f
        var side = 0
    }

    private class FallenBookState {
        var on = false
        var x = 0f
        var y = 0f
        var vy = 0f
    }

    private val frame = FrameState()
    private val actor = ActorState()
    private val nb = NeighborState()
    private val knock = KnockState()
    private val fallen = FallenBookState()

    // Public slider & physics state
    var volumePercent: Int = initialVolume.coerceIn(0, 100)
    var x: Float = volumePercent / 100f // normalized lens position (0f..1f)
    var velocity: Float = 0f
    var stretch: Float = 0f
    var stretchV: Float = 0f
    var lift: Float = 0f
    var liftTarget: Float = 0f
    var wobble: Float = 0f

    var beat: Float = 0f
    private var halfCount: Int = 0
    var kick: Float = 0f
    var anim: Float = 0f
    var lampNow: Float = 0f
    var party: Float = 0f
    var ballDrop: Float = 0f
    private var shakeT: Float = 0f
    private var shakeBig: Float = 0f
    var shiftX: Int = 0
    var shiftY: Int = 0
    private var spin: Float = 0f
    private var zeeAcc: Float = 0f

    private val poseTargetBuf = FloatArray(22)
    private val poseBlendBuf = FloatArray(22)
    private val poseFromBuf = FloatArray(22)
    private var hasLastPose = false
    private var hasFromPose = false
    private val tmp = IntArray(80 * 80)

    // Precomputed bilinear upsample lookup tables for 264x72 bloom pass
    private val gx0Lut = IntArray(BW)
    private val gx1Lut = IntArray(BW)
    private val fxLut = FloatArray(BW)
    private val gy0Lut = IntArray(BH)
    private val gy1Lut = IntArray(BH)
    private val fyLut = FloatArray(BH)

    // Scratch puppet attributes
    private var attrEyes = 0
    private var attrMouth = 0
    private var attrPhones = 0
    private var attrBook = 0
    private var attrToeUp = 0
    private var attrFlip = -1f

    private var worldAcc = 0f

    private class SeededRng(seed: Long) {
        private var a = seed.toInt()
        fun next(): Float {
            a += 0x6d2b79f5
            var t = a
            t = (t xor (t ushr 15)) * (t or 1)
            t = t xor (t + ((t xor (t ushr 7)) * (t or 61)))
            val u = (t xor (t ushr 14)).toLong() and 0xFFFFFFFFL
            return u.toFloat() / 4294967296f
        }
    }

    private class PuppetColors(
        val H: Int, val hi: Int, val S: Int, val D: Int,
        val E: Int, val C: Int, val O: Int,
        val T: Int, val TD: Int, val TS: Int,
        val P: Int, val PD: Int, val B: Int
    )

    private val RES = PuppetColors(
        M_HAIR, M_HAIR_HI, M_SKIN, M_SKIN_D,
        M_EYE, M_CHEEK, M_MOUTH,
        M_SHIRT, M_SHIRT_D, M_STRIPE,
        M_PANTS, M_PANTS_D, M_SHOE
    )
    private val NEXT = PuppetColors(
        M_NB_HAIR, M_NB_HAIR, M_NB_SKIN, M_NB_SKIN_D,
        M_EYE, M_NB_SKIN_D, M_EYE,
        M_NB_SHIRT, M_NB_SHIRT_D, M_NB_STRIPE,
        M_NB_PANTS, M_NB_PANTS_D, M_NB_SHOE
    )

    val currentMode: ResidentMode
        get() = when {
            volumePercent == 0 -> ResidentMode.SLEEP
            volumePercent <= READ_TO -> ResidentMode.READ
            volumePercent <= TAP_TO -> ResidentMode.TAP
            volumePercent < MAX_FROM -> ResidentMode.DANCE
            else -> ResidentMode.WILD
        }

    init {
        for (y in 0 until BH) {
            for (wx in 0 until BW) {
                thrBuf[y * BW + wx] = (bayerAt(wx, y) + 0.5f) / 16f
            }
        }

        val cellW = BW.toFloat() / GRID_W
        val cellH = BH.toFloat() / GRID_H
        emitScale = (1f / (cellW * cellH)) * (2.1f / 255f)
        for (y in 0 until BH) {
            for (wx in 0 until BW) {
                val gx = floor((wx + 0.5f) / cellW).toInt().coerceIn(0, GRID_W - 1)
                val gy = floor((y + 0.5f) / cellH).toInt().coerceIn(0, GRID_H - 1)
                gridOf[y * BW + wx] = (gy * GRID_W + gx) * 3
            }
        }
        for (px in 0 until BW) {
            val gx = ((px + 0.5f) / cellW - 0.5f).coerceIn(0f, (GRID_W - 1).toFloat())
            val g0 = floor(gx).toInt()
            gx0Lut[px] = g0
            gx1Lut[px] = min(g0 + 1, GRID_W - 1)
            fxLut[px] = gx - g0
        }
        for (py in 0 until BH) {
            val gy = ((py + 0.5f) / cellH - 0.5f).coerceIn(0f, (GRID_H - 1).toFloat())
            val g0 = floor(gy).toInt()
            gy0Lut[py] = g0
            gy1Lut[py] = min(g0 + 1, GRID_H - 1)
            fyLut[py] = gy - g0
        }

        // Framed art
        for (v in 0 until FRAME_H) {
            for (u in 0 until FRAME_W) {
                val edge = min(min(u, v), min(FRAME_W - 1 - u, FRAME_H - 1 - v))
                val m = when {
                    edge == 0 -> if (u == 0 || v == 0) M_ART_FR_HI else M_ART_FR
                    edge == 1 -> M_ART_FR
                    edge == 2 -> M_ART_MAT
                    else -> {
                        val hill = 9.5f + sin(u * 0.75f) * 1.2f - abs(u - 8) * 0.28f
                        val hillFar = 10.5f - sin(u * 0.5f + 2f) * 1.5f
                        when {
                            hypot(u - 12.5f, v - 6.5f) < 2f -> M_ART_SUN
                            v > 11 -> if ((u + v) % 3 == 0) M_ART_SKY2 else M_ART_SEA
                            v > hill + 1f -> M_ART_M2
                            v > hillFar -> M_ART_M1
                            else -> if (v < 6) M_ART_SKY else if ((u + v) % 2 == 0) M_ART_SKY2 else M_ART_SKY
                        }
                    }
                }
                art[v * FRAME_W + u] = m
            }
        }

        // Bookshelf books
        val rBooks = SeededRng(9091)
        val kinds = intArrayOf(M_BK_S, M_BK_U, M_BK_A, M_BK_G, M_BK_P, M_BK_T, M_BK_C, M_BK_K, M_BK_U, M_BK_S)
        for (fy in intArrayOf(18, 29, 40, 51)) {
            var bx = 63
            while (bx < 90) {
                val w = 2 + floor(rBooks.next() * 3f).toInt()
                if (bx + w > 91) break
                val h = 5 + floor(rBooks.next() * 3.5f).toInt()
                if (rBooks.next() < 0.14f) {
                    bx += 2 + floor(rBooks.next() * 2f).toInt()
                    continue
                }
                books.add(
                    Book(
                        x = bx,
                        w = w,
                        h = h,
                        y = fy,
                        m = kinds[floor(rBooks.next() * kinds.size).toInt()],
                        band = rBooks.next() < 0.5f,
                        id = books.size
                    )
                )
                bx += w
            }
        }
        fallBook = books.lastOrNull { it.y == 40 } ?: books.last()

        val rStars = SeededRng(7711)
        for (i in 0 until 18) {
            stars.add(Star(101 + floor(rStars.next() * 36f).toInt(), 11 + floor(rStars.next() * 14f).toInt(), rStars.next()))
        }
        for (i in 0 until 26) {
            lights.add(
                LightWin(
                    102 + floor(rStars.next() * 17f).toInt() * 2,
                    25 + floor(rStars.next() * 5f).toInt() * 2,
                    if (i < 4) 0f else 0.04f + rStars.next() * 0.9f
                )
            )
        }

        val rDots = SeededRng(555)
        val dotMats = intArrayOf(M_DOT_P, M_DOT_T, M_DOT_A, M_DOT_C)
        for (i in 0 until 34) {
            dots.add(DiscoDot(rDots.next() * (PI * 2f).toFloat(), (rDots.next() - 0.5f) * 1.3f, dotMats[i % 4], rDots.next() < 0.3f))
        }

        buildBase()
        warmupTo(volumePercent)
    }

    fun warmupTo(volume: Int) {
        volumePercent = volume.coerceIn(0, 100)
        x = volumePercent / 100f
        velocity = 0f
        stretch = 0f
        stretchV = 0f
        wobble = 0f
        val want = wantMode()
        actor.mode = want
        actor.x = if (seatedMode(want)) SOFA_X else DANCE_X
        actor.tween = 1f
        actor.startle = 0f
        nb.light = if (x >= 0.86f) 1f else 0f
        lampNow = if (volumePercent > 0) 1f else 0f
        party = smoothstep(0.62f, 0.72f, x)
        ballDrop = if (party > 0.02f) 1f else 0f
        for (i in 0 until 90) {
            stepWorld(1f / 30f)
        }
        renderWorld()
    }

    /**
     * Advances lens spring physics every display frame (~60-120fps) and steps the pixel world at 30Hz.
     * Returns true if visual state changed and a Canvas redraw is needed.
     */
    fun stepFrame(dtRaw: Float): Boolean {
        val dt = dtRaw.coerceIn(0.001f, 0.05f)
        val prevX = x
        val prevStretch = stretch
        val prevLift = lift
        val prevWobble = wobble

        // Critical damped spring for lens position x
        val target = volumePercent / 100f
        val omega = 24f
        val decay = exp(-omega * dt)
        val away = x - target
        val carry = (velocity + omega * away) * dt
        x = (target + (away + carry) * decay).coerceIn(0f, 1f)
        velocity = (velocity - omega * carry) * decay
        if (abs(target - x) < 0.0002f && abs(velocity) < 0.002f) {
            x = target
            velocity = 0f
        }

        // Lens jelly stretch & lift & wobble
        val goal = (abs(velocity) * 0.5f).coerceIn(0f, 1f)
        val springDt = min(dt, 1f / 40f)
        stretchV += (190f * (goal - stretch) - 12f * stretchV) * springDt
        stretch += stretchV * springDt
        if (abs(goal - stretch) < 0.0005f && abs(stretchV) < 0.002f) {
            stretch = goal
            stretchV = 0f
        }
        lift += (liftTarget - lift) * (1f - exp(-dt * 14f))
        if (abs(liftTarget - lift) < 0.001f) lift = liftTarget
        wobble = max(wobble * exp(-dt * 3.4f), (abs(velocity) * 0.9f).coerceIn(0f, 1f))
        if (wobble < 0.0015f) wobble = 0f

        var rendered = false
        // World steps at 30 Hz (with 4ms slack)
        worldAcc += dt
        if (worldAcc >= (1f / 30f) - 0.004f) {
            stepWorld(min(worldAcc, 0.1f))
            renderWorld()
            worldAcc = 0f
            rendered = true
        }

        return rendered ||
            x != prevX ||
            abs(stretch - prevStretch) > 0.0004f ||
            abs(lift - prevLift) > 0.0005f ||
            wobble != prevWobble
    }

    // ---- Drawing primitives ----
    private fun put(x: Int, y: Int, m: Int) {
        val px = x + OX
        val py = y + OY
        if (px < 0 || py < 0 || px >= BW || py >= BH) return
        matBuf[py * BW + px] = m
    }

    private fun rect(x: Int, y: Int, w: Int, h: Int, m: Int) {
        for (j in 0 until h) {
            for (i in 0 until w) {
                put(x + i, y + j, m)
            }
        }
    }

    private inline fun disc(cx: Int, cy: Int, r: Float, fn: (px: Int, py: Int, d: Float, dx: Int, dy: Int) -> Unit) {
        val R = ceil(r).toInt()
        for (dy in -R..R) {
            for (dx in -R..R) {
                val d = hypot(dx.toFloat(), dy.toFloat())
                if (d <= r) fn(cx + dx, cy + dy, d, dx, dy)
            }
        }
    }

    private fun glyph(cells: List<Cell>, x: Int, y: Int, m: Int, rim: Int = -1) {
        if (rim >= 0) {
            for (c in cells) {
                put(x + c.x - 1, y + c.y, rim)
                put(x + c.x + 1, y + c.y, rim)
                put(x + c.x, y + c.y - 1, rim)
                put(x + c.x, y + c.y + 1, rim)
            }
        }
        for (c in cells) put(x + c.x, y + c.y, m)
    }

    private fun mix(a: Float, b: Float, t: Float): Float = a + (b - a) * t

    private fun smoothstep(a: Float, b: Float, v: Float): Float {
        val t = ((v - a) / (b - a)).coerceIn(0f, 1f)
        return t * t * (3f - 2f * t)
    }

    // ---- Static Room Construction ----
    private fun roomAt(x: Int, y: Int): Int {
        if (y < 3 || y >= 67) {
            if (y == 2 || y == 67) return M_CUT
            return if ((x - y) % 7 == 0) M_SLAB_LT else M_SLAB
        }
        if (x in WALL_X until WALL_X + 8) {
            if (x == WALL_X || x == WALL_X + 7) return M_CUT
            val row = y shr 1
            if ((y and 1) == 1) return M_BRICK
            return if (((x + (row and 1) * 2) and 3) == 0) M_BRICK else M_BRICK_LT
        }
        if (x >= WALL_X + 8) {
            if (y < 49) return if ((x + 400) % 5 == 0) M_NB_WALL_D else M_NB_WALL
            if (y < 52) return M_NB_TRIM
            return M_NB_FLOOR
        }
        if (y < 5) return if (y == 3) M_TRIM else M_TRIM_D
        if (y < 49) {
            val rowBand = (y shr 3) and 1
            val dot = ((x + 400 + rowBand * 5) % 10 == 0 && y % 8 == 3) ||
                ((x + 400 + rowBand * 5) % 10 == 5 && y % 8 == 7)
            return if (dot) M_WALL_D else M_WALL
        }
        if (y == 49 || y == 50) return M_TRIM
        if (y == 51) return M_TRIM_D

        val bands = intArrayOf(52, 54, 56, 59, 62, 67)
        var band = 0
        while (band < 4 && y >= bands[band + 1]) band++
        if (y == bands[band] && band > 0) return M_FLOOR_D
        val span = intArrayOf(11, 13, 16, 19, 24)[band]
        val shifted = x + 400 + band * 7
        if (shifted % span == 0) return M_FLOOR_D
        val plank = floor(shifted.toFloat() / span).toInt() * 13 + band * 5
        return if (plank % 5 == 0) M_FLOOR_LT else M_FLOOR
    }

    private fun paintRug() {
        for (y in 55 until 65) {
            val inset = (64 - y) * 0.8f
            val l = (150 + inset).roundToInt()
            val r = (204 - inset).roundToInt()
            for (x in l..r) {
                val edge = x - l < 2 || r - x < 2 || y == 55 || y == 64
                val stripe = ((x + y * 2) shr 2) % 3 == 0
                put(x, y, if (edge) M_RUG_LT else if (stripe) M_RUG_D else M_RUG)
            }
            if (y % 2 == 0) {
                put(l - 1, y, M_RUG_LT)
                put(r + 1, y, M_RUG_LT)
            }
        }
    }

    private fun paintWindow() {
        val X0 = 100
        val X1 = 138
        val Y0 = 10
        val Y1 = 36
        for (y in Y0 until Y1) {
            for (x in X0 until X1) {
                val v = (y - Y0).toFloat() / (Y1 - Y0)
                val d = bayerAt(x + OX, y + OY) / 16f
                val t = v + (d - 0.5f) * 0.16f
                val m = if (t < 0.34f) M_SKY0 else if (t < 0.68f) M_SKY1 else M_SKY2
                put(x, y, m)
            }
        }
        disc(128, 17, 4.4f) { x, y, _, dx, dy ->
            val crater = (dx == -1 && dy == -1) || (dx == 2 && dy == 0) || (dx == -2 && dy == 2) || (dx == 1 && dy == 2)
            put(x, y, if (crater || dx + dy > 4) M_MOON_D else M_MOON)
        }
        val r = SeededRng(4242)
        for (layer in 0 until 2) {
            var x = X0 + 1
            while (x < X1 - 1) {
                val w = 3 + floor(r.next() * 6f).toInt()
                val h = (if (layer == 0) 5 else 2) + floor(r.next() * 6f).toInt()
                rect(x, Y1 - h, w, h, if (layer == 0) M_BLD_F else M_BLD)
                x += w + (if (layer == 0) 0 else floor(r.next() * 2f).toInt())
            }
        }
        rect(X0 - 1, Y0 - 1, X1 - X0 + 2, 1, M_TRIM)
        rect(X0 - 1, Y0, 1, Y1 - Y0, M_TRIM)
        rect(X1, Y0, 1, Y1 - Y0, M_TRIM_D)
        rect(119, Y0, 1, Y1 - Y0, M_TRIM_D)
        rect(X0, 23, X1 - X0, 1, M_TRIM_D)
        rect(X0 - 2, Y1, X1 - X0 + 4, 2, M_TRIM)
        rect(X0 - 2, Y1 + 1, X1 - X0 + 4, 1, M_TRIM_D)
        rect(94, 7, 50, 1, M_WOOD_DD)
        rect(93, 6, 2, 3, M_WOOD)
        rect(143, 6, 2, 3, M_WOOD)
    }

    private fun paintSofa() {
        rect(99, 56, 44, 1, M_FLOOR_D)
        rect(102, 57, 38, 1, M_FLOOR_D)
        rect(102, 38, 36, 10, M_SOFA)
        rect(103, 37, 34, 1, M_SOFA_HI)
        rect(102, 38, 36, 1, M_SOFA_HI)
        for (y in 39 until 48) {
            put(114, y, M_SOFA_D)
            put(126, y, M_SOFA_D)
        }
        rect(102, 47, 36, 2, M_SOFA_HI)
        rect(102, 49, 36, 5, M_SOFA)
        rect(102, 52, 36, 2, M_SOFA_D)
        put(114, 47, M_SOFA_D)
        put(114, 48, M_SOFA_D)
        put(126, 47, M_SOFA_D)
        put(126, 48, M_SOFA_D)
        for (ax in intArrayOf(97, 137)) {
            rect(ax, 43, 6, 11, M_SOFA)
            rect(ax + 1, 42, 4, 1, M_SOFA_HI)
            rect(ax, 43, 6, 2, M_SOFA_HI)
            rect(ax, 51, 6, 3, M_SOFA_D)
        }
        rect(99, 54, 2, 3, M_WOOD_DD)
        rect(139, 54, 2, 3, M_WOOD_DD)
        rect(104, 41, 9, 6, M_PILLOW)
        rect(105, 40, 7, 1, M_PILLOW)
        rect(105, 47, 7, 1, M_PILLOW_D)
        put(104, 41, M_SOFA)
        put(112, 41, M_SOFA)
        rect(105, 42, 2, 1, M_BK_HI)
    }

    private fun paintShelf() {
        rect(60, 8, 34, 46, M_WOOD_D)
        rect(60, 8, 34, 2, M_WOOD_LT)
        rect(59, 7, 36, 1, M_WOOD_HI)
        rect(60, 8, 2, 46, M_WOOD)
        rect(92, 8, 2, 46, M_WOOD)
        rect(62, 10, 30, 42, M_WOOD_DD)
        for (y in intArrayOf(18, 29, 40, 51)) {
            rect(62, y, 30, 2, M_WOOD_LT)
            rect(62, y + 2, 30, 1, M_BAFFLE)
        }
        rect(60, 54, 34, 2, M_WOOD_DD)
        rect(60, 56, 36, 1, M_FLOOR_D)
    }

    private fun paintPot() {
        rect(12, 57, 16, 2, M_FLOOR_D)
        for (y in 50 until 58) {
            val inset = (y - 50) / 3
            rect(14 + inset, y, 12 - inset * 2, 1, M_POT)
            put(14 + inset, y, M_POT_HI)
            put(15 + inset, y, M_POT_HI)
            put(25 - inset, y, M_POT_D)
        }
        rect(13, 48, 14, 2, M_POT_HI)
        rect(13, 49, 14, 1, M_POT)
        rect(14, 48, 12, 1, M_SOIL)
    }

    private fun paintCabinet() {
        rect(186, 38, 19, 14, M_WOOD)
        rect(186, 38, 19, 1, M_WOOD_HI)
        rect(187, 40, 8, 10, M_WOOD_D)
        rect(196, 40, 8, 10, M_WOOD_D)
        rect(187, 40, 8, 1, M_WOOD_LT)
        rect(196, 40, 8, 1, M_WOOD_LT)
        put(194, 45, M_METAL_HI)
        put(196, 45, M_METAL_HI)
        rect(187, 52, 2, 3, M_WOOD_DD)
        rect(202, 52, 2, 3, M_WOOD_DD)
        rect(186, 55, 19, 1, M_FLOOR_D)
        rect(188, 35, 15, 3, M_BAFFLE)
        rect(188, 35, 15, 1, M_CONE_HI)
        put(200, 36, M_LED_OFF)
    }

    private fun paintDoor() {
        rect(-32, 13, 24, 39, M_WOOD_D)
        rect(-30, 15, 20, 37, M_WOOD)
        rect(-28, 17, 16, 14, M_WOOD_LT)
        rect(-28, 34, 16, 15, M_WOOD_LT)
        rect(-27, 18, 14, 12, M_WOOD)
        rect(-27, 35, 14, 13, M_WOOD)
        rect(-12, 32, 2, 2, M_METAL_HI)
        rect(-4, 18, 1, 38, M_WOOD_DD)
        rect(-7, 55, 7, 1, M_WOOD_DD)
        rect(-7, 20, 7, 1, M_WOOD_DD)
        rect(-7, 21, 3, 14, M_CURTAIN_D)
        rect(-7, 21, 1, 14, M_CURTAIN)
    }

    private fun paintNextRoom() {
        rect(222, 45, 40, 9, M_NB_BED)
        rect(222, 45, 40, 2, M_NB_BED_HI)
        rect(222, 54, 40, 2, M_WOOD_DD)
        rect(220, 38, 3, 18, M_WOOD_D)
        rect(223, 43, 9, 3, M_NB_SHEET)
        rect(250, 18, 16, 2, M_WOOD_D)
        rect(252, 13, 3, 5, M_NB_LAMP)
        rect(257, 12, 2, 6, M_BK_U)
        rect(259, 13, 2, 5, M_BK_G)
        rect(232, 16, 11, 9, M_NB_WALL_D)
        rect(233, 17, 9, 7, M_NB_TRIM)
    }

    private fun buildLight() {
        for (py in 0 until BH) {
            for (px in 0 until BW) {
                val x = px - OX
                val y = py - OY
                val i = py * BW + px
                val inRoom = x < WALL_X && y in 3 until 67
                val inNext = x >= WALL_X + 8 && y in 3 until 67
                var c = 0f
                var l = 0f
                var mn = 0f
                var nbLight = 0f
                if (inRoom) {
                    val dxRoom = (x - 120f) / 130f
                    c = 0.84f + 0.16f * exp(-dxRoom * dxRoom)
                    if (y < 12) c -= (12 - y) * 0.012f
                    val dx = (x - LAMP_X).toFloat()
                    val dy = (y - LAMP_Y) * 1.05f
                    val d2 = dx * dx + dy * dy
                    val fall = 1f / (1f + d2 / (34f * 34f))
                    val cone = abs(dy) / sqrt(d2 + 1f)
                    l = fall * (0.34f + 0.66f * smoothstep(0.08f, 0.66f, cone)) * 1.3f
                    mn = 0.1f
                    if (y >= 53) {
                        val shear = (y - 53) * 0.7f
                        val inPatch = x >= 103 + shear && x <= 135 + shear && abs(x - (119 + shear)) > 1f
                        if (inPatch) mn += 0.16f
                    }
                    if ((y in 37 until 42 && x in 102 until 138) || (y in 42 until 54 && x in 97 until 143)) mn += 0.1f
                    val dxMoon = (x - 119f) / 34f
                    mn += 0.05f * exp(-dxMoon * dxMoon) * (if (y < 53) 1f else 0.4f)
                }
                if (inNext) {
                    val d = hypot(x - 238f, y - 24f) / 34f
                    nbLight = 1f / (1f + d * d)
                }
                ceilMap[i] = c
                lampMap[i] = l
                moonMap[i] = mn
                nextMap[i] = nbLight
            }
        }
    }

    private fun buildBase() {
        for (py in 0 until BH) {
            for (px in 0 until BW) {
                matBuf[py * BW + px] = roomAt(px - OX, py - OY)
            }
        }
        paintRug()
        paintDoor()
        paintWindow()
        paintShelf()
        paintPot()
        paintSofa()
        paintCabinet()
        paintNextRoom()
        rect(FRAME_X - FRAME_W / 2, FRAME_Y + 2, FRAME_W, FRAME_H, M_WALL_HI)
        System.arraycopy(matBuf, 0, baseBuf, 0, size)
        buildLight()
    }

    // ---- Simulation Logic ----
    private fun seatedMode(m: String): Boolean = m == "sleep" || m == "read" || m == "tap"

    private fun wantMode(): String = when {
        volumePercent == 0 -> "sleep"
        volumePercent <= READ_TO -> "read"
        volumePercent <= TAP_TO -> "tap"
        volumePercent < MAX_FROM -> "dance"
        else -> "wild"
    }

    private fun isMax(): Boolean = volumePercent >= MAX_FROM

    private fun lensWorldX(): Float {
        // Core width 240 centered in pill travel span
        return (x * (CORE_W - 36f)) + 18f
    }

    private fun waveReach(): Float = (lensWorldX() - SPK_X + 22f).coerceIn(16f, (WALL_X - SPK_X - 1).toFloat())

    private fun waveFront(wx: Float): Float {
        var best = 0f
        val dist = abs(wx - SPK_X)
        for (w in waves) {
            val near = 1f - abs(w.r - dist) / 5f
            if (near > 0f && w.p * near > best) best = w.p * near
        }
        return best
    }

    private fun setPoseTarget(
        hx: Float, hy: Float, cx: Float, cy: Float, nx: Float, ny: Float,
        af0: Float, af1: Float, af2: Float, af3: Float,
        ab0: Float, ab1: Float, ab2: Float, ab3: Float,
        lf0: Float, lf1: Float, lf2: Float, lf3: Float,
        lb0: Float, lb1: Float, lb2: Float, lb3: Float
    ): FloatArray {
        val b = poseTargetBuf
        b[0] = hx; b[1] = hy; b[2] = cx; b[3] = cy; b[4] = nx; b[5] = ny
        b[6] = af0; b[7] = af1; b[8] = af2; b[9] = af3
        b[10] = ab0; b[11] = ab1; b[12] = ab2; b[13] = ab3
        b[14] = lf0; b[15] = lf1; b[16] = lf2; b[17] = lf3
        b[18] = lb0; b[19] = lb1; b[20] = lb2; b[21] = lb3
        return b
    }

    private fun poseFor(mode: String): FloatArray {
        val n = floor(beat).toInt()
        val ph = beat - n
        val c = sin(beat * PI.toFloat())
        attrEyes = 0
        attrMouth = 0
        attrPhones = 0
        attrBook = 0
        attrToeUp = 0
        attrFlip = -1f
        return when (mode) {
            "sleep" -> {
                attrEyes = 1
                setPoseTarget(-3f, -11f, -8f, -5f, -4f, 1f, -3f, 4f, -1f, 6f, -3f, 4f, -2f, 6f, 6f, -1f, 11f, 1f, 5f, 0f, 10f, 2f)
            }
            "read" -> {
                val bob = if (n % 4 == 0 && ph < 0.3f) 1f else 0f
                attrEyes = if (actor.blink > 0f) 2 else 1
                attrPhones = 1
                attrBook = 1
                attrFlip = if (actor.pageT > 0f) actor.pageT else -1f
                setPoseTarget(0f, -10f, 0f, -9f, 1f, -1f + bob, 3f, 6f, 7f, 7f, 2f, 6f, 6f, 8f, 5f, 1f, 6f, 10f, 4f, 1f, 3f, 10f)
            }
            "tap" -> {
                val down = ph < 0.36f
                attrEyes = if (actor.blink > 0f) 1 else 0
                attrPhones = 2
                attrToeUp = if (ph > 0.5f) 1 else 0
                val sway = c * 0.8f
                val fingers = if (ph > 0.8f) -1f else 0f
                setPoseTarget(0f, -10f, sway, -9f, sway * 0.5f, if (down) 0f else -1f, 2f, 5f, 5f, 8f + fingers, 1f, 5f, 4f, 8f, 5f, 1f, 6f, 10f, 4f, 1f, 3f, 10f)
            }
            "dance" -> {
                val amp = ((x * 100f - TAP_TO) / (MAX_FROM - TAP_TO)).coerceIn(0f, 1f)
                val bounce = abs(c)
                val dip = (1f - bounce) * (1f + amp)
                val hx = c * (1f + 2f * amp)
                val liftF = if (c < 0f) -c * (2f + 2f * amp) else 0f
                val liftB = if (c > 0f) c * (2f + 2f * amp) else 0f
                val fF = 3f - hx
                val fB = -3f - hx
                val legH = 12f - dip
                attrEyes = if (ph < 0.5f) 2 else 0
                attrMouth = if (ph < 0.42f) 1 else 0
                attrPhones = 2
                setPoseTarget(
                    hx, -12f + dip, -c * 0.8f, -9f, c * 0.6f, -1f + (if (ph < 0.3f) 1f else 0f),
                    3f, 4f - c * (2f + 3f * amp) - amp * 3f, 5f + amp, 1f - c * (3f + 5f * amp) - amp * 6f,
                    -3f, 4f + c * (2f + 3f * amp) - amp * 3f, -5f - amp, 1f + c * (3f + 5f * amp) - amp * 6f,
                    fF * 0.5f + 1f, legH * 0.5f - liftF * 0.5f, fF, legH - liftF,
                    fB * 0.5f - 1f, legH * 0.5f - liftB * 0.5f, fB, legH - liftB
                )
            }
            "wild" -> {
                val j = abs(c)
                val jump = j * j * 5f
                val tuck = j * 3f
                val wag = sin(beat * PI.toFloat() * 2f)
                attrEyes = 2
                attrMouth = 1
                attrPhones = 2
                setPoseTarget(
                    c * 2f, -12f - jump, -c, -9f, c * 0.8f, if (ph < 0.4f) 0f else -1f,
                    4f, -5f + wag, 6f + wag, -12f + wag,
                    -4f, -5f - wag, -6f + wag, -12f - wag,
                    3f, 6f - tuck * 0.5f, 4f, 12f - tuck,
                    -3f, 6f - tuck * 0.5f, -4f, 12f - tuck
                )
            }
            "startle" -> {
                attrEyes = 0
                attrMouth = 1
                attrPhones = 2
                setPoseTarget(0f, -13f, -1f, -9f, -1f, -1f, 4f, 3f, 6f, -2f, -4f, 3f, -6f, -2f, 2f, 7f, 2f, 13f, -2f, 7f, -2f, 13f)
            }
            "walk" -> {
                val s = sin(actor.step * PI.toFloat())
                attrPhones = 2
                attrEyes = if (actor.blink > 0f) 1 else 0
                setPoseTarget(
                    0f, -12f - abs(s) * 0.8f, 0f, -9f, 0f, -1f,
                    s * -2f, 5f, s * -3f, 9f,
                    s * 2f, 5f, s * 3f, 9f,
                    1f + s * 2f, 6f, s * 4f, 12f - max(0f, -s) * 2f,
                    -1f - s * 2f, 6f, -s * 4f, 12f - max(0f, s) * 2f
                )
            }
            "tidy" -> {
                attrPhones = 2
                setPoseTarget(0f, -12f, 0f, -9f, 0f, -1f, 4f, -3f, 7f, -10f, -1f, 5f, -1f, 9f, 1f, 6f, 1f, 12f, -1f, 6f, -1f, 12f)
            }
            else -> setPoseTarget(0f, -12f, 0f, -9f, 0f, -1f, 1f, 5f, 1f, 10f, -1f, 5f, -1f, 10f, 1f, 6f, 1f, 12f, -1f, 6f, -1f, 12f)
        }
    }

    private fun setMode(mode: String) {
        if (mode == actor.mode) return
        if (hasLastPose) {
            System.arraycopy(poseBlendBuf, 0, poseFromBuf, 0, 22)
            hasFromPose = true
            actor.tween = 0f
        } else {
            hasFromPose = false
            actor.tween = 1f
        }
        actor.mode = mode
    }

    private fun stepActor(dt: Float) {
        val want = wantMode()
        actor.tween = min(1f, actor.tween + dt / 0.26f)
        actor.startle = max(0f, actor.startle - dt)
        actor.blink = max(0f, actor.blink - dt)
        actor.nextBlink -= dt
        if (actor.nextBlink <= 0f) {
            actor.blink = 0.13f
            actor.nextBlink = 1.8f + Random.nextFloat() * 3.2f
        }
        actor.page -= dt
        if (actor.page <= 0f) {
            actor.pageT = 0.42f
            actor.page = 4.4f + Random.nextFloat() * 3f
        }
        actor.pageT = max(0f, actor.pageT - dt)

        if (actor.mode == "walk") {
            actor.next = want
            actor.goal = if (seatedMode(want)) SOFA_X else DANCE_X
            if (seatedMode(want) && frame.rest != 0f && actor.x > SOFA_X + 30f) {
                actor.goal = TIDY_X
                actor.next = "tidy"
            }
            val delta = actor.goal - actor.x
            val speed = 54f + abs(velocity) * 120f
            if (abs(delta) > 0.6f) {
                val move = min(abs(delta), speed * dt)
                actor.x += sign(delta) * move
                actor.facing = sign(delta)
                actor.step += move * 0.2f
            } else {
                actor.x = actor.goal
                setMode(actor.next)
                if (actor.next == "tidy") actor.tidy = 0.85f
            }
            return
        }
        if (actor.mode == "tidy") {
            actor.facing = -1f
            actor.tidy -= dt
            if (actor.tidy < 0.45f) frame.rest = 0f
            if (!seatedMode(want)) {
                actor.next = want
                setMode(want)
            } else if (actor.tidy <= 0f) {
                actor.goal = SOFA_X
                actor.next = want
                setMode("walk")
            }
            return
        }
        if (actor.mode != want) {
            if (seatedMode(actor.mode) == seatedMode(want)) {
                setMode(want)
            } else {
                actor.goal = if (seatedMode(want)) SOFA_X else DANCE_X
                actor.next = want
                setMode("walk")
            }
        }
        when {
            seatedMode(actor.mode) -> actor.facing = 1f
            actor.startle > 0f -> actor.facing = 1f
            actor.mode == "wild" -> actor.facing = if (floor(beat / 4f).toInt() % 2 == 0) 1f else -1f
            actor.mode == "dance" -> actor.facing = if (floor(beat / 8f).toInt() % 2 == 0) 1f else -1f
        }
    }

    private fun knockHit() {
        nb.hit = 0.14f
        shakeBig = 0.14f
        wobble = max(wobble, 0.6f)
        knock.side = (knock.side + 1) % 3
        val ky = KNOCK_Y[knock.side]
        dons.add(DonGlyph(WALL_X - 7, ky, 0.48f))
        frame.rest = min(frame.rest + 2.6f, 12f)
        frame.av += (if (Random.nextFloat() < 0.5f) -1f else 1f) * 42f
        for (i in 0 until 7) {
            particles.add(
                Particle(
                    150f + Random.nextFloat() * 56f, 5f,
                    (Random.nextFloat() - 0.5f) * 8f, 10f + Random.nextFloat() * 20f,
                    1.1f + Random.nextFloat() * 0.7f, M_DUST, 40f
                )
            )
        }
        for (i in 0 until 4) {
            particles.add(
                Particle(
                    (WALL_X - 1).toFloat(), 18f + Random.nextFloat() * 24f,
                    -14f - Random.nextFloat() * 20f, Random.nextFloat() * 10f,
                    0.5f, M_DUST, 50f
                )
            )
        }
        if (actor.mode == "wild" && actor.startle <= 0f && knock.left == 2) actor.startle = 0.62f
        if (!fallen.on && Random.nextFloat() < 0.8f) {
            fallen.on = true
            fallen.x = fallBook.x.toFloat()
            fallen.y = (fallBook.y - fallBook.h).toFloat()
            fallen.vy = 0f
        }
    }

    private fun stepWorld(dt: Float) {
        anim += dt
        val prevN = floor(beat).toInt()
        beat += (dt * BPM) / 60f
        val n = floor(beat).toInt()
        val ph = beat - n
        kick = exp(-ph * 4.2f)
        val crossedHalf = floor(beat * 2f).toInt() != halfCount
        halfCount = floor(beat * 2f).toInt()

        val power = x
        if (crossedHalf && volumePercent > 0) {
            val isDown = halfCount % 2 == 0
            if (isDown || power > 0.45f) waves.add(Wave(8f, power * (if (isDown) 1f else 0.62f)))
        }
        val waveSpeed = 34f + 46f * power
        for (w in waves) {
            w.r += waveSpeed * dt
            if (volumePercent > 0) w.p = min(w.p, max(power, 0.05f))
        }
        val reach = waveReach()
        var wi = waves.size - 1
        while (wi >= 0) {
            if (waves[wi].r > reach || waves.size > 24) waves.removeAt(wi)
            wi--
        }

        // Lights & party decorations
        lampNow += ((if (volumePercent > 0) 1f else 0f) - lampNow) * (1f - exp(-dt * 10f))
        party += (smoothstep(0.62f, 0.72f, x) - party) * (1f - exp(-dt * 4f))
        ballDrop += ((if (party > 0.02f) 1f - ballDrop else -ballDrop)) * (1f - exp(-dt * 2.4f))
        spin += dt * 1.1f

        stepActor(dt)

        nb.mode = if (x >= 0.86f) {
            if (isMax()) "knock" else "up"
        } else {
            "bed"
        }
        val wantLight = if (nb.mode == "bed") 0f else 1f
        nb.light += (wantLight - nb.light) * (1f - exp(-dt * 6f))
        nb.hit = max(0f, nb.hit - dt)

        // Neighbor knocks
        if (isMax()) {
            if (knock.left > 0) {
                knock.gap -= dt
                if (knock.gap <= 0f) {
                    knock.left -= 1
                    knock.gap = 0.24f
                    knockHit()
                    if (knock.left == 0) knock.wait = 2.3f + Random.nextFloat() * 0.7f
                }
            } else {
                knock.wait -= dt
                if (knock.wait <= 0f) {
                    knock.left = 3
                    knock.gap = 0f
                }
            }
        } else {
            knock.left = 0
            knock.wait = 1.1f
        }

        // Screen shake
        shakeT = max(0f, shakeT - dt)
        shakeBig = max(0f, shakeBig - dt)
        if (n != prevN && isMax()) shakeT = 0.11f
        when {
            shakeBig > 0f -> {
                shiftX = if (Random.nextFloat() < 0.5f) -2 else 2
                shiftY = if (Random.nextFloat() < 0.5f) -1 else 1
            }
            shakeT > 0f -> {
                shiftX = if (n % 2 == 0) 1 else -1
                shiftY = if (shakeT > 0.06f) 1 else 0
            }
            else -> {
                shiftX = 0
                shiftY = 0
            }
        }

        // Frame swing
        if (isMax() && n != prevN) frame.av += (if (n % 2 == 0) -1f else 1f) * 16f
        else if (x > 0.8f && n != prevN) frame.av += (if (n % 2 == 0) -1f else 1f) * 3f
        val accel = -90f * (frame.a - frame.rest) - 6.5f * frame.av
        frame.av += accel * dt
        frame.a += frame.av * dt

        // Fallen book
        if (fallen.on) {
            fallen.vy += 180f * dt
            fallen.y += fallen.vy * dt
            if (fallen.y > 54f) {
                fallen.y = 54f
                fallen.vy = 0f
            }
            if (seatedMode(actor.mode)) fallen.on = false
        }

        // Particles
        var pi = particles.size - 1
        while (pi >= 0) {
            val p = particles[pi]
            p.life -= dt
            p.vy += p.g * dt
            p.x += p.vx * dt
            p.y += p.vy * dt
            if (p.life <= 0f || p.y > 64f) particles.removeAt(pi)
            pi--
        }
        while (particles.size > 90) particles.removeAt(particles.lastIndex)
        if (actor.mode == "wild" && n != prevN) {
            particles.add(
                Particle(
                    actor.x + (Random.nextFloat() - 0.5f) * 8f, 28f,
                    (Random.nextFloat() - 0.5f) * 30f, -16f,
                    0.5f, M_SWEAT, 110f
                )
            )
        }

        var di = dons.size - 1
        while (di >= 0) {
            dons[di].life -= dt
            if (dons[di].life <= 0f) dons.removeAt(di)
            di--
        }

        // Sleep Z's
        if (actor.mode == "sleep") {
            zeeAcc += dt
            if (zeeAcc > 1.7f) {
                zeeAcc = 0f
                zees.add(Zee(120f, 34f, 2.6f))
            }
        }
        var zi = zees.size - 1
        while (zi >= 0) {
            val z = zees[zi]
            z.life -= dt
            z.y -= dt * 5.2f
            z.x += sin(z.life * 2.4f) * dt * 3.6f
            if (z.life <= 0f || actor.mode != "sleep") zees.removeAt(zi)
            zi--
        }
    }

    // ---- Dynamic Scene Drawing ----
    private fun drawWindowLife() {
        for (s in stars) {
            val tw = sin(anim * (1.1f + s.s * 3.4f) + s.s * 40f)
            if (tw < -0.55f) continue
            val here = matBuf[(s.y + OY) * BW + s.x + OX]
            if (here == M_SKY0 || here == M_SKY1 || here == M_SKY2) {
                put(s.x, s.y, if (tw > 0.2f) M_STAR else M_STAR_D)
            }
        }
        for (l in lights) {
            val here = matBuf[(l.y + OY) * BW + l.x + OX]
            if ((here == M_BLD || here == M_BLD_F) && x >= l.thr) {
                put(l.x, l.y, M_BLD_W)
            }
        }
    }

    private fun drawCurtain(x0: Int, w: Int, side: Int) {
        val push = waveFront(x0 + w / 2f) * 2.2f
        for (i in 0 until w) {
            val u = i.toFloat() / w
            val fold = sin(u * 12f + (sin(anim * 1.3f + i * 0.5f) * 0.5f + push))
            val hem = 41 + sin(i * 1.7f).roundToInt()
            val swing = (u * (if (side > 0) 1f else 0.4f) + 0.1f) * push * side
            for (y in 8 until hem) {
                val off = (swing * ((y - 8) / 33f)).roundToInt()
                val m = if (fold > 0.45f) M_CURTAIN_HI else if (fold < -0.35f) M_CURTAIN_D else M_CURTAIN
                put(x0 + i + off, y, if (y >= hem - 2) M_CURTAIN_D else m)
            }
        }
    }

    private fun drawPlant() {
        val push = waveFront(20f)
        val baseX = 20
        val baseY = 48
        for (y in baseY downTo baseY - 30) {
            val lean = (sin((baseY - y) * 0.09f) * 1.2f).roundToInt()
            put(baseX + lean, y, M_STEM)
            put(baseX + lean + 1, y, M_LEAF_D)
        }
        LEAVES.forEachIndexed { index, leaf ->
            val rise = leaf[0]
            val dir = leaf[1]
            val len = leaf[2]
            val wid = leaf[3]
            val stem = leaf[4]
            val sway = sin(anim * 1.15f + index * 1.7f) * 0.035f + push * 0.2f * (if (index % 2 == 0) 1f else -1f)
            val a = dir + sway
            val jx = baseX + (sin(rise * 0.09f) * 1.2f).roundToInt()
            val jy = (baseY - rise).toInt()
            val lx = jx + cos(a) * stem
            val ly = jy - sin(a) * stem
            val stemSteps = stem.toInt()
            for (s in 0..stemSteps) {
                val u = s.toFloat() / stem
                put(mix(jx.toFloat(), lx, u).roundToInt(), mix(jy.toFloat(), ly, u).roundToInt(), M_STEM)
            }
            val ca = cos(a)
            val sa = sin(a)
            val R = ceil(len + wid).toInt()
            for (dy in -R..R) {
                for (dx in -R..R) {
                    val u = dx * ca - dy * sa
                    if (u < 0f || u > len) continue
                    val sag = (u * u * 0.028f) * (if (ca >= 0f) 1f else -1f)
                    val v = dx * sa + dy * ca - sag * ca
                    val t = u / len
                    val half = wid * sin(t.pow(0.72f) * PI.toFloat())
                    if (abs(v) > half) continue
                    val notch = abs(v) > half * 0.55f && (floor(u).toInt() % 4 == 3) && t > 0.15f
                    if (notch) continue
                    var m = if (v * (if (ca >= 0f) -1f else 1f) > 0.4f) M_LEAF_HI else M_LEAF
                    if (v * (if (ca >= 0f) -1f else 1f) < -half * 0.34f) m = M_LEAF_D
                    if (abs(v) < 0.5f) m = M_LEAF_D
                    put((lx + dx).roundToInt(), (ly + dy).roundToInt(), m)
                }
            }
        }
    }

    private fun drawSpeaker() {
        val hop = if (x > 0.9f && kick > 0.62f) -1 else 0
        val X = 32
        val Y = 18 + hop
        rect(X, Y, 26, 38, M_WOOD_D)
        rect(X, Y, 26, 1, M_WOOD_HI)
        rect(X, Y, 2, 38, M_WOOD)
        rect(X + 24, Y, 2, 38, M_WOOD_DD)
        rect(X + 2, Y + 2, 22, 34, M_BAFFLE)
        rect(X + 1, 56, 4, 1, M_WOOD_DD)
        rect(X + 21, 56, 4, 1, M_WOOD_DD)

        rect(X + 1, 11 + hop, 24, 7, M_METAL)
        rect(X + 1, 11 + hop, 24, 1, M_METAL_HI)
        rect(X + 3, 13 + hop, 15, 2, M_LED_OFF)
        val level = (x * (0.72f + 0.34f * kick)).coerceIn(0f, 1f)
        val lit = (level * 15f).roundToInt()
        for (i in 0 until lit) {
            val m = if (i < 8) M_LED_G else if (i < 12) M_LED_A else M_LED_R
            rect(X + 3 + i, 13 + hop, 1, 2, if (i % 2 == 0) m else M_LED_OFF)
        }
        disc(X + 21, 14 + hop, 2.2f) { px, py, _, _, _ -> put(px, py, M_BAFFLE) }
        val dial = -2.2f + x * 4.4f
        put(X + 21 + (sin(dial) * 2f).roundToInt(), 14 + hop - (cos(dial) * 2f).roundToInt(), M_METAL_HI)
        put(X + 3, 16 + hop, if (volumePercent > 0) M_LED_A else M_LED_OFF)

        disc(SPK_X, 26 + hop, 4.4f) { px, py, d, dx, dy ->
            when {
                d > 3.3f -> put(px, py, M_RING)
                d > 1.6f -> put(px, py, if (dx + dy < 0) M_CONE_HI else M_CONE)
                else -> put(px, py, M_CAP)
            }
        }
        val pump = if (volumePercent > 0) kick * x else 0f
        val capR = 3f + pump * 2f
        val ripple = pump * 3f
        disc(SPK_X, SPK_Y + hop, 10.4f) { px, py, d, dx, dy ->
            val m = when {
                d > 9.3f -> M_RING
                d > 8.2f -> if (dx + dy < 0) M_CONE_HI else M_CONE_D
                d > capR -> {
                    val band = (d + ripple) % 3f
                    if (band < 1f) M_CONE_D else if (dx + dy < -4) M_CONE_HI else M_CONE
                }
                else -> if (dx + dy < 0) M_METAL_HI else M_CAP
            }
            put(px, py, m)
        }
        for (si in 0..3) {
            put(SPK_X + SPK_SCREW_X[si], SPK_Y + SPK_SCREW_Y[si] + hop, M_METAL)
        }
    }

    private fun drawBooks() {
        for (b in books) {
            if (fallen.on && b === fallBook) continue
            val push = waveFront(b.x.toFloat()) * (if (x > 0.75f) 2.2f else 1f)
            val hopNow = (push * (0.6f + ((b.id * 7) % 5) * 0.2f)).roundToInt()
            val ty = b.y - b.h - hopNow
            rect(b.x, ty, b.w, b.h, b.m)
            if (b.w > 2) rect(b.x + b.w - 1, ty, 1, b.h, M_BK_D)
            if (b.band) rect(b.x, ty + 1, b.w, 1, M_BK_HI)
            else if (b.w > 2) put(b.x + 1, ty + 2, M_BK_HI)
        }
        if (fallen.on) {
            val y = fallen.y.roundToInt()
            rect(fallBook.x, y, fallBook.h, 2, fallBook.m)
            rect(fallBook.x, y, fallBook.h, 1, M_BK_HI)
        }
    }

    private fun drawLamp() {
        val on = lampNow > 0.5f
        val push = waveFront(LAMP_X.toFloat())
        val lean = (push * (if (x > 0.75f) 1.4f else 0.4f) * (if (halfCount % 2 != 0) 1f else -1f)).roundToInt()
        rect(LAMP_X - 4, 55, 9, 2, M_POLE)
        rect(LAMP_X - 3, 55, 7, 1, M_POLE_HI)
        rect(LAMP_X, 22, 1, 33, M_POLE)
        for (i in 0 until 11) {
            val y = 11 + i
            val half = (4f + i * 0.32f).roundToInt()
            for (dx in -half..half) {
                val e = abs(dx).toFloat() / half
                val m = if (on) {
                    val hot = i / 11f - e * 0.55f + bayerAt(dx + 8, y) / 40f
                    when {
                        i == 10 -> M_BULB
                        hot > 0.44f -> M_SHADE_HOT
                        hot > 0.04f -> M_SHADE_ON
                        else -> M_SHADE_RIM
                    }
                } else {
                    if (e > 0.66f) M_SHADE_D else M_SHADE
                }
                put(LAMP_X + dx + lean, y, m)
            }
        }
    }

    private fun drawFrame() {
        val angle = (frame.a * PI / 180.0).toFloat()
        val ca = cos(angle)
        val sa = sin(angle)
        val reach = FRAME_W + 4
        fun artAt(px: Int, py: Int): Int {
            val dx = px + 0.5f - FRAME_X
            val dy = py + 0.5f - FRAME_Y
            val iu = floor(ca * dx + sa * dy + FRAME_W / 2f).toInt()
            val iv = floor(-sa * dx + ca * dy - 2f).toInt()
            return if (iu in 0 until FRAME_W && iv in 0 until FRAME_H) iv * FRAME_W + iu else -1
        }
        for (y in FRAME_Y - 1 until FRAME_Y + FRAME_H + 8) {
            for (px in FRAME_X - reach..FRAME_X + reach) {
                if (artAt(px, y) >= 0) continue
                if (artAt(px - 1, y - 1) >= 0) {
                    put(px, y, M_FRAME_SH)
                    continue
                }
                val dx = px + 0.5f - FRAME_X
                val dy = y + 0.5f - FRAME_Y
                val u = ca * dx + sa * dy
                val v = -sa * dx + ca * dy
                if (v >= 0f && v < 2f && abs(abs(u) - v * 3.2f) < 0.7f) put(px, y, M_WIRE)
            }
        }
        for (y in FRAME_Y until FRAME_Y + FRAME_H + 8) {
            for (px in FRAME_X - reach..FRAME_X + reach) {
                val at = artAt(px, y)
                if (at >= 0) put(px, y, art[at])
            }
        }
        put(FRAME_X, FRAME_Y, M_WOOD_DD)
    }

    private fun drawRecord() {
        val turning = volumePercent > 0
        rect(190, 33, 11, 2, M_CONE_D)
        rect(191, 32, 9, 1, M_CONE_D)
        val at = if (turning) floor(anim * 16f).toInt() % 9 else 3
        put(191 + at, 32, M_CONE_HI)
        put(190 + ((at + 5) % 11), 33, M_CONE_HI)
        rect(195, 33, 2, 1, M_BK_A)
        val jump = if (nb.hit > 0f) 1 else 0
        rect(199, 31 - jump, 4, 1, M_METAL_HI)
        put(202, 32, M_METAL)
        put(202, 33, M_METAL)
        put(199, 32 - jump, M_METAL)
        put(200, 36, if (volumePercent > 0) M_LED_A else M_LED_OFF)
    }

    private fun drawBall() {
        if (ballDrop < 0.02f) return
        val cy = mix(0f, 15f, ballDrop).roundToInt()
        val swing = (sin(anim * 1.6f) * (if (isMax()) 1.6f else 0.6f)).roundToInt()
        val bx = BALL_X + swing
        for (y in 3 until cy - 3) put(if (y < cy - 8) BALL_X else bx, y, M_WIRE)
        if (cy < 4) return
        disc(bx, cy, 4.3f) { px, py, d, dx, dy ->
            val lon = floor(dx * 0.9f + spin * 6f).toInt()
            val check = (lon + dy) and 1
            val glint = sin(lon * 12.9f + dy * 78.2f + floor(spin * 10f)) > 0.8f
            var m = if (check != 0) M_BALL else M_BALL_D
            if (glint || (dx < -1 && dy < -1 && d < 3.2f)) m = M_BALL_HI
            put(px, py, m)
        }
    }

    private fun addCone(sx: Int, lean: Float, spread: Float, ci: Int) {
        for (y in 6..66) {
            val dy = y - 5
            val cx = sx + lean * dy
            var half = 1.5f + spread * dy
            if (y > 57) half *= sqrt(max(0f, 1f - ((y - 57) / 9.5f).pow(2)))
            val x0 = ceil(cx - half).toInt()
            val x1 = floor(cx + half).toInt()
            for (wx in x0..x1) {
                if (wx >= WALL_X) continue
                val px = wx + OX
                val py = y + OY
                if (px < 0 || py < 0 || px >= BW || py >= BH) continue
                val th = bayerAt(px, py) / 16f
                if (th > party) continue
                val edge = half - abs(wx - cx)
                if (edge < 2f && th > edge / 2f) continue
                tintBuf[py * BW + px] = ci + 1
            }
        }
    }

    private fun drawParty() {
        if (party < 0.02f) return
        val t = anim
        val pump = 1f + kick * 0.14f
        val fast = if (isMax()) 1.7f else 1f
        addCone(90, sin(t * 0.71f * fast) * 0.8f, 0.24f * pump, 0)
        addCone(172, sin(t * 0.63f * fast + 4f) * 0.62f, 0.25f * pump, 1)
        if (isMax()) addCone(130, sin(t * 0.53f * fast + 2f) * 0.72f, 0.22f * pump, 2)
        for (fi in 0 until PARTY_FIXTURE_X.size) {
            val fx = PARTY_FIXTURE_X[fi]
            rect(fx - 1, 5, 3, 1, M_BAFFLE)
            put(fx, 6, M_LED_A)
        }
        if (ballDrop > 0.5f) {
            for (d in dots) {
                val a = d.lon + spin
                val facing = cos(a)
                if (facing < 0.05f) continue
                val px = (BALL_X + sin(a) * 128f * cos(d.lat)).roundToInt()
                val py = (28f + sin(d.lat) * 34f + facing * 8f).roundToInt()
                if (px >= WALL_X - 1 || py < 5 || py > 65 || px + OX < 0 || px + OX >= BW) continue
                val here = matBuf[(py + OY) * BW + px + OX]
                if (here == M_SKY0 || here == M_SKY1 || here == M_SKY2) continue
                put(px, py, d.m)
                if (d.big) {
                    put(px + 1, py, d.m)
                    put(px, py + 1, d.m)
                    put(px + 1, py + 1, d.m)
                }
            }
        }
    }

    private fun plotWave(wx: Float, wy: Float, m: Int) {
        val py = wy.roundToInt()
        if (py < 4 || py > 66) return
        val px = wx.roundToInt()
        if (px >= WALL_X) return
        put(px, py, m)
    }

    private fun drawWaves() {
        if (volumePercent == 0) return
        val reach = waveReach()
        fun arc(r: Float, p: Float, m: Int, drop0: Float) {
            val fade = (r / reach).coerceIn(0f, 1f)
            val span = 0.44f + p * 0.74f
            val step = 0.72f / max(r, 6f)
            var a = -span
            while (a <= span) {
                val wx = SPK_X + cos(a) * r
                val wy = SPK_Y + sin(a) * r * 0.94f
                val edge = abs(a) / span
                val drop = drop0 + fade * fade * fade * 0.8f + edge * edge * edge * edge * 0.7f
                if (bayerAt(wx.roundToInt() + OX, wy.roundToInt() + OY) / 16f >= drop) {
                    plotWave(wx, wy, m)
                }
                a += step
            }
        }
        fun ring(r: Float, p: Float) {
            if (r < 4f) return
            val fade = (r / reach).coerceIn(0f, 1f)
            val m = if (fade < 0.3f) M_WAVE_HI else if (fade < 0.72f) M_WAVE else M_WAVE_D
            val thick = 1 + (p * 2.2f).roundToInt()
            for (i in thick - 1 downTo 0) {
                arc(r - i, p, if (i == 0) m else if (fade < 0.5f) M_WAVE else M_WAVE_D, if (i == 0) 0f else 0.05f * i)
            }
            if (p > 0.34f) arc(r - thick - 1, p, M_WAVE_D, 0.32f)
            if (p > 0.66f) arc(r - thick - 3, p, M_WAVE_D, 0.6f)
        }
        for (w in waves) ring(w.r, w.p)
        if (x > 0.3f) {
            for (w in waves) {
                if (w.r > 26f) continue
                val step = 0.75f / max(w.r, 6f)
                var a = -0.5f
                while (a <= 0.5f) {
                    val wx = SPK_X - cos(a) * w.r
                    val wy = SPK_Y + sin(a) * w.r * 0.9f
                    if (bayerAt(wx.roundToInt() + OX, wy.roundToInt() + OY) / 16f >= w.r / 26f) {
                        plotWave(wx, wy, M_WAVE_D)
                    }
                    a += step
                }
            }
        }
    }

    // ---- Articulated Puppet ----
    private fun tput(tx: Float, ty: Float, m: Int) {
        val ix = tx.roundToInt() + 40
        val iy = ty.roundToInt() + 66
        if (ix < 0 || iy < 0 || ix >= 80 || iy >= 80) return
        tmp[iy * 80 + ix] = m
    }

    private fun tblock(tx: Int, ty: Int, w: Int, h: Int, m: Int) {
        for (j in 0 until h) {
            for (i in 0 until w) {
                tput((tx + i).toFloat(), (ty + j).toFloat(), m)
            }
        }
    }

    private fun tline(x0: Float, y0: Float, x1: Float, y1: Float, w: Int, m: Int) {
        val steps = max(1, ceil(max(abs(x1 - x0), abs(y1 - y0))).toInt())
        val off = (w - 1) shr 1
        for (s in 0..steps) {
            val u = s.toFloat() / steps
            tblock(mix(x0, x1, u).roundToInt() - off, mix(y0, y1, u).roundToInt() - off, w, w, m)
        }
    }

    private fun headTo(nx: Int, ny: Int, set: PuppetColors, eyes: Int, mouth: Int, phones: Int) {
        val left = nx - 6
        val headTop = ny - 10
        for (c in HEAD_CELLS) {
            val m = when (c.ch) {
                'H' -> set.H
                'h' -> set.hi
                'S' -> set.S
                'C' -> set.C
                '1' -> if (eyes == 0 || eyes == 2) set.E else set.S
                '2' -> if (eyes == 0 || eyes == 1) set.E else set.S
                '3' -> if (mouth == 1) set.O else set.D
                '4' -> if (mouth == 1) set.O else set.S
                else -> -1
            }
            if (m >= 0) tput((left + c.x).toFloat(), (headTop + c.y).toFloat(), m)
        }
        if (phones == 1) {
            tblock(left + 3, headTop - 1, 6, 1, M_PHONE_D)
            tput((left + 2).toFloat(), headTop.toFloat(), M_PHONE_D)
            tput((left + 9).toFloat(), headTop.toFloat(), M_PHONE_D)
            tput((left + 1).toFloat(), (headTop + 1).toFloat(), M_PHONE_D)
            tblock(left + 1, headTop + 2, 1, 2, M_PHONE_D)
            tblock(left + 2, headTop + 4, 3, 4, M_PHONE)
            tblock(left + 1, headTop + 5, 1, 2, M_PHONE_D)
        } else if (phones == 2) {
            tblock(left + 3, headTop + 10, 7, 1, M_PHONE_D)
            tblock(left + 2, headTop + 9, 2, 2, M_PHONE)
            tblock(left + 8, headTop + 9, 2, 2, M_PHONE)
        }
    }

    private fun stampPuppet(
        wx: Float, wy: Float, p: FloatArray, f: Float, set: PuppetColors,
        eyes: Int, mouth: Int, phones: Int, book: Int, toeUp: Int, flip: Float
    ) {
        tmp.fill(0)
        val hipX = p[0]
        val hipY = p[1]
        val chX = hipX + p[2]
        val chY = hipY + p[3]
        val shX = chX
        val shY = chY + 1f
        val nX = chX + p[4]
        val nY = chY + p[5]

        fun arm(i: Int, dark: Boolean) {
            val ex = shX + p[i]
            val ey = shY + p[i + 1]
            val hx = shX + p[i + 2]
            val hy = shY + p[i + 3]
            tline(shX, shY, ex, ey, 2, if (dark) set.TD else set.T)
            tline(ex, ey, hx, hy, 2, if (dark) set.D else set.S)
            tblock(hx.roundToInt() - 1, hy.roundToInt() - 1, 2, 2, if (dark) set.D else set.S)
        }

        fun leg(i: Int, dark: Boolean, toe: Boolean) {
            val kx = hipX + p[i]
            val ky = hipY + p[i + 1]
            val fx = hipX + p[i + 2]
            val fy = hipY + p[i + 3]
            tline(hipX, hipY, kx, ky, 3, if (dark) set.PD else set.P)
            tline(kx, ky, fx, fy, 3, if (dark) set.PD else set.P)
            val sx = fx.roundToInt() - 1
            val sy = fy.roundToInt()
            if (toe) {
                tblock(sx, sy - 1, 3, 2, set.B)
                tblock(sx + 3, sy - 2, 2, 1, set.B)
                tput((sx + 2).toFloat(), (sy - 2).toFloat(), set.B)
            } else {
                tblock(sx, sy - 1, 5, 2, set.B)
                tput((sx + 1).toFloat(), (sy - 2).toFloat(), set.B)
            }
        }

        arm(10, true)
        leg(18, true, false)
        tblock(hipX.roundToInt() - 4, hipY.roundToInt() - 1, 8, 3, set.P)
        val steps = max(1, ceil(max(abs(chX - hipX), abs(chY - hipY))).toInt())
        for (s in 0..steps) {
            val u = s.toFloat() / steps
            val cx = mix(hipX, chX, u).roundToInt()
            val cy = mix(hipY - 1f, chY + 1f, u).roundToInt()
            val m = if (s % 3 == 1) set.TS else set.T
            tblock(cx - 4, cy - 1, 8, 2, m)
            tblock(cx - 4, cy - 1, 1, 2, set.TD)
        }
        tput(chX, chY, set.S)
        leg(14, false, toeUp == 1)
        tblock(nX.roundToInt() - 1, nY.roundToInt() - 1, 3, 2, set.D)
        headTo(nX.roundToInt(), nY.roundToInt(), set, eyes, mouth, phones)
        if (book == 1) {
            val hx = (shX + p[8]).roundToInt()
            val hy = (shY + p[9]).roundToInt()
            tblock(hx - 3, hy - 5, 8, 6, M_BK_T)
            tblock(hx - 2, hy - 6, 6, 1, M_BK_HI)
            tblock(hx - 3, hy - 5, 1, 6, M_BK_D)
            tblock(hx + 1, hy - 5, 1, 6, M_BK_D)
            if (flip > 0f) {
                val fx = mix((hx + 4).toFloat(), (hx - 3).toFloat(), 1f - flip / 0.42f).roundToInt()
                tblock(fx, hy - 6, 1, 5, M_BK_HI)
            }
        }
        arm(6, false)

        val X0 = wx.roundToInt()
        val Y0 = wy.roundToInt()
        for (iy in 0 until 80) {
            for (ix in 0 until 80) {
                if (tmp[iy * 80 + ix] == 0) continue
                val sx = ix - 40
                val sy = iy - 66
                if (ix == 0 || tmp[iy * 80 + ix - 1] == 0) put(X0 + (if (f > 0f) sx - 1 else -sx + 1), Y0 + sy, M_OUTLINE)
                if (ix == 79 || tmp[iy * 80 + ix + 1] == 0) put(X0 + (if (f > 0f) sx + 1 else -sx - 1), Y0 + sy, M_OUTLINE)
                if (iy == 0 || tmp[(iy - 1) * 80 + ix] == 0) put(X0 + (if (f > 0f) sx else -sx), Y0 + sy - 1, M_OUTLINE)
                if (iy == 79 || tmp[(iy + 1) * 80 + ix] == 0) put(X0 + (if (f > 0f) sx else -sx), Y0 + sy + 1, M_OUTLINE)
            }
        }
        for (iy in 0 until 80) {
            for (ix in 0 until 80) {
                val m = tmp[iy * 80 + ix]
                if (m == 0) continue
                put(X0 + (if (f > 0f) ix - 40 else -(ix - 40)), Y0 + iy - 66, m)
            }
        }
    }

    private fun drawSleeper() {
        val breath = 0.5f + 0.5f * sin(anim * 1.55f)
        val rise = (breath * 1.4f).roundToInt()
        val fx = 103
        val fy = 36
        for (c in SLEEP_FACE) {
            val m = when (c.ch) {
                'H' -> M_MOON_HAIR
                'E' -> M_MOON_EYE
                'C', 'M' -> M_MOON_SKIN_D
                else -> M_MOON_SKIN
            }
            put(fx + c.x, fy + c.y, m)
        }
        val X0 = 114
        val X1 = 136
        for (wx in X0..X1) {
            val u = (wx - X0).toFloat() / (X1 - X0)
            val hump = sin(min(u * 1.22f, 1f) * PI.toFloat()) * 5.5f + 2f + (if (u < 0.45f) rise else 0) + (if (u > 0.8f) 1 else 0)
            val ty = (48f - hump).roundToInt()
            put(wx, ty - 1, M_OUTLINE)
            for (y in ty..49) {
                val stripe = (wx + y * 2) % 9 < 3
                put(wx, y, if (y == ty) M_BLANKET_HI else if (stripe) M_BLANKET_D else M_BLANKET)
            }
        }
        for (wx in X0 + 2 until X1) {
            put(wx, 50 + (if ((wx * 3) % 5 == 0) 1 else 0), M_BLANKET_D)
        }
        val bSize = if (breath > 0.12f) 0.8f + breath * 1.8f else 0f
        if (bSize > 0f) {
            val bx = fx + 11 + bSize.roundToInt()
            val by = fy + 3 - bSize.roundToInt()
            disc(bx, by, bSize + 0.4f) { px, py, d, dx, dy ->
                if (d > bSize - 0.6f || (dx == -1 && dy == -1)) put(px, py, M_BUBBLE)
            }
        }
        for (z in zees) {
            val rows = if (z.life > 1.5f) G_Z_SMALL else G_Z
            if (z.life < 0.5f && floor(z.life * 12f).toInt() % 2 == 0) continue
            glyph(rows, z.x.roundToInt(), z.y.roundToInt(), M_ZEE)
        }
    }

    private fun drawActor() {
        val mode = if (actor.startle > 0f) "startle" else actor.mode
        if (mode == "sleep" && actor.tween >= 1f) {
            drawSleeper()
            poseFor("sleep")
            System.arraycopy(poseTargetBuf, 0, poseBlendBuf, 0, 22)
            hasLastPose = true
            return
        }
        val target = poseFor(mode)
        if (hasFromPose && actor.tween < 1f) {
            val e = actor.tween * actor.tween * (3f - 2f * actor.tween)
            for (i in 0 until 22) {
                poseBlendBuf[i] = mix(poseFromBuf[i], target[i], e)
            }
        } else {
            System.arraycopy(target, 0, poseBlendBuf, 0, 22)
        }
        hasLastPose = true
        rect(130, 44, 7, 3, M_BLANKET)
        rect(130, 44, 7, 1, M_BLANKET_HI)
        stampPuppet(actor.x, FLOOR_Y.toFloat(), poseBlendBuf, actor.facing, RES, attrEyes, attrMouth, attrPhones, attrBook, attrToeUp, attrFlip)
        if (mode == "startle") {
            glyph(G_MARK, actor.x.roundToInt() + 6, FLOOR_Y - 38, M_DON, M_OUTLINE)
        }
    }

    private fun drawNeighbor() {
        if (nb.mode == "bed") {
            for (wx in 230 until 250) {
                val u = (wx - 230) / 20f
                val hump = (sin(u * PI.toFloat()) * 4f + 2f).roundToInt()
                for (y in 46 - hump until 50) {
                    put(wx, y, if (y == 46 - hump) M_NB_BED_HI else M_NB_BED)
                }
            }
            rect(225, 40, 6, 4, M_NB_HAIR)
            rect(227, 42, 4, 2, M_NB_SKIN)
            return
        }
        if (nb.mode == "up") {
            val p = setPoseTarget(0f, -12f, 0f, -9f, 0f, -1f, 3f, 4f, 5f, 2f, 2f, 5f, 5f, 3f, 1f, 6f, 1f, 12f, -1f, 6f, -1f, 12f)
            stampPuppet(226f, FLOOR_Y.toFloat(), p, -1f, NEXT, 0, 0, 0, 0, 0, -1f)
            return
        }
        val hit = if (nb.hit > 0.03f) 1f else 0f
        val p = setPoseTarget(0f, -12f, hit, -9f, hit, -1f, 4f, -2f, 4f + 3f * hit, -5f, -1f, 5f, -1f, 9f, 2f, 6f, 2f, 12f, -2f, 6f, -2f, 12f)
        stampPuppet(224f, FLOOR_Y.toFloat(), p, -1f, NEXT, 1, 0, 0, 0, 0, -1f)
        if (hit > 0f) {
            val hitX = WALL_X + 9
            for (sp in SPARKS) put(hitX + sp[0], 36 + sp[1], M_BURST)
        }
    }

    private fun drawDons() {
        for (d in dons) {
            val jolt = if (d.life > 0.4f) -1 else 0
            glyph(G_DO, d.x, d.y + jolt, M_DON, M_OUTLINE)
            glyph(G_N, d.x + 11, d.y + jolt, M_DON, M_OUTLINE)
        }
    }

    private fun drawMotes() {
        if (lampNow < 0.5f) return
        for (i in 0 until 9) {
            val s = i * 37.3f
            val wx = LAMP_X - 22f + ((s * 7f + anim * (1.5f + (i % 3))) % 44f)
            val wy = 26f + ((s * 3f + anim * (0.9f + (i % 2) * 0.7f)) % 28f)
            if (bayerAt(wx.roundToInt(), wy.roundToInt()) > 8) continue
            put(wx.roundToInt(), wy.roundToInt(), M_MOTE)
        }
    }

    private fun boxBlur(src: FloatArray, dst: FloatArray, w: Int, h: Int, r: Int) {
        val sz = (r * 2 + 1).toFloat()
        for (y in 0 until h) {
            val rowOff = y * w * 3
            for (c in 0 until 3) {
                var sum = 0f
                for (i in -r..r) sum += src[rowOff + i.coerceIn(0, w - 1) * 3 + c]
                for (i in 0 until w) {
                    dst[rowOff + i * 3 + c] = sum / sz
                    sum += src[rowOff + (i + r + 1).coerceIn(0, w - 1) * 3 + c] - src[rowOff + (i - r).coerceIn(0, w - 1) * 3 + c]
                }
            }
        }
        for (i in 0 until w) {
            for (c in 0 until 3) {
                var sum = 0f
                for (j in -r..r) sum += dst[j.coerceIn(0, h - 1) * w * 3 + i * 3 + c]
                for (j in 0 until h) {
                    src[j * w * 3 + i * 3 + c] = sum / sz
                    sum += dst[(j + r + 1).coerceIn(0, h - 1) * w * 3 + i * 3 + c] - dst[(j - r).coerceIn(0, h - 1) * w * 3 + i * 3 + c]
                }
            }
        }
    }

    fun renderWorld() {
        System.arraycopy(baseBuf, 0, matBuf, 0, size)
        tintBuf.fill(0)
        drawWindowLife()
        drawCurtain(95, 9, 1)
        drawCurtain(134, 9, -1)
        drawPlant()
        drawSpeaker()
        drawBooks()
        drawFrame()
        drawRecord()
        drawLamp()
        drawBall()
        drawParty()
        drawWaves()
        drawNeighbor()
        drawMotes()
        drawActor()
        drawDons()
        for (p in particles) put(p.x.roundToInt(), p.y.roundToInt(), p.m)

        // Exact lighting & Bayer 4x4 dithered quantization from @Lattice_Node
        val warm = smoothstep(0.22f, 0.42f, x)
        val maxNow = if (isMax()) 1f else 0f
        var amb = mix(0.03f, 0.88f, warm)
        amb = mix(amb, 0.56f, party)
        amb += maxNow * kick * 0.16f
        val lamp = lampNow * mix(0.82f, 0.34f, warm)
        val nextLight = 0.17f + nb.light * 0.46f

        glowRaw.fill(0f)
        var hasGlow = false
        for (i in 0 until size) {
            val m = matBuf[i]
            val L = amb * ceilMap[i] + lamp * lampMap[i] + moonMap[i] + nextLight * nextMap[i]
            val lf = L * 7f
            var lv = lf.toInt()
            val frac = lf - lv
            if (frac > 0.42f && (frac >= 0.58f || (frac - 0.42f) / 0.16f > thrBuf[i])) lv += 1
            if (lv > 7) lv = 7
            val tint = tintBuf[i]
            val id = if (tint != 0) tintTable[(m * 3 + tint - 1) * 8 + lv] else litTable[m * 8 + lv]
            val c = paletteArgb[id]
            pixels[i] = c
            val w = glowOf[m]
            if (w > 0f) {
                hasGlow = true
                val at = gridOf[i]
                val cr = ((c ushr 16) and 0xFF).toFloat()
                val cg = ((c ushr 8) and 0xFF).toFloat()
                val cb = (c and 0xFF).toFloat()
                val ws = w * emitScale
                glowRaw[at] += cr * ws
                glowRaw[at + 1] += cg * ws
                glowRaw[at + 2] += cb * ws
            }
        }

        if (hasGlow) {
            // Glow bloom (near + far box blur, composited via screen blend)
            System.arraycopy(glowRaw, 0, glowNearBuf, 0, glowRaw.size)
            boxBlur(glowNearBuf, glowTemp, GRID_W, GRID_H, 1)
            boxBlur(glowNearBuf, glowTemp, GRID_W, GRID_H, 1)
            System.arraycopy(glowRaw, 0, glowFarBuf, 0, glowRaw.size)
            boxBlur(glowFarBuf, glowTemp, GRID_W, GRID_H, 3)
            boxBlur(glowFarBuf, glowTemp, GRID_W, GRID_H, 3)
            for (gi in glowNearBuf.indices) glowNearBuf[gi] += glowFarBuf[gi] * 0.6f

            for (py in 0 until BH) {
                val gy0 = gy0Lut[py]
                val gy1 = gy1Lut[py]
                val fy = fyLut[py]
                val oneMinusFy = 1f - fy
                val rowOff = py * BW
                val rowY0 = gy0 * GRID_W
                val rowY1 = gy1 * GRID_W
                for (px in 0 until BW) {
                    val gx0 = gx0Lut[px]
                    val gx1 = gx1Lut[px]
                    val fx = fxLut[px]
                    val oneMinusFx = 1f - fx

                    val i00 = (rowY0 + gx0) * 3
                    val i10 = (rowY0 + gx1) * 3
                    val i01 = (rowY1 + gx0) * 3
                    val i11 = (rowY1 + gx1) * 3

                    val w00 = oneMinusFx * oneMinusFy
                    val w10 = fx * oneMinusFy
                    val w01 = oneMinusFx * fy
                    val w11 = fx * fy

                    val gr = ((glowNearBuf[i00] * w00 + glowNearBuf[i10] * w10 + glowNearBuf[i01] * w01 + glowNearBuf[i11] * w11) * 0.78f).coerceIn(0f, 1f)
                    val gg = ((glowNearBuf[i00 + 1] * w00 + glowNearBuf[i10 + 1] * w10 + glowNearBuf[i01 + 1] * w01 + glowNearBuf[i11 + 1] * w11) * 0.78f).coerceIn(0f, 1f)
                    val gb = ((glowNearBuf[i00 + 2] * w00 + glowNearBuf[i10 + 2] * w10 + glowNearBuf[i01 + 2] * w01 + glowNearBuf[i11 + 2] * w11) * 0.78f).coerceIn(0f, 1f)

                    if (gr > 0.002f || gg > 0.002f || gb > 0.002f) {
                        val idx = rowOff + px
                        val orig = pixels[idx]
                        val wr = ((orig ushr 16) and 0xFF) / 255f
                        val wg = ((orig ushr 8) and 0xFF) / 255f
                        val wb = (orig and 0xFF) / 255f

                        val outR = ((1f - (1f - wr) * (1f - gr)) * 255f).roundToInt().coerceIn(0, 255)
                        val outG = ((1f - (1f - wg) * (1f - gg)) * 255f).roundToInt().coerceIn(0, 255)
                        val outB = ((1f - (1f - wb) * (1f - gb)) * 255f).roundToInt().coerceIn(0, 255)
                        pixels[idx] = (0xFF shl 24) or (outR shl 16) or (outG shl 8) or outB
                    }
                }
            }
        }

        bitmap.setPixels(pixels, 0, BW, 0, 0, BW, BH)
    }
}
