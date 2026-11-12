package com.example.resident

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Exact OKLab 8-tone quantized pixel-art palette and material table
 * ported from @Lattice_Node's slider-resident specification.
 *
 * Uses the 5 authentic tokens:
 * bg      = #e9e5ee
 * surface = #a8703f
 * fg      = #231a3f
 * muted   = #6a80b4
 * accent  = #ff7b3a
 */
object ResidentPalette {
    val TONES = floatArrayOf(0.17f, 0.25f, 0.34f, 0.44f, 0.55f, 0.67f, 0.79f, 0.91f)
    const val NT = 8

    // Ramp indices
    const val RK = 0
    const val RU = 1
    const val RW = 2
    const val RS = 3
    const val RA = 4
    const val RG = 5
    const val RC = 6
    const val RP = 7
    const val RT = 8
    const val LP = 9
    const val LT = 10
    const val LA = 11
    const val RN = 12

    // Material IDs
    const val M_NONE = 0
    const val M_SLAB = 1
    const val M_SLAB_LT = 2
    const val M_CUT = 3
    const val M_BRICK = 4
    const val M_BRICK_LT = 5
    const val M_WALL = 6
    const val M_WALL_D = 7
    const val M_WALL_HI = 8
    const val M_FRAME_SH = 9
    const val M_TRIM = 10
    const val M_TRIM_D = 11
    const val M_FLOOR = 12
    const val M_FLOOR_D = 13
    const val M_FLOOR_LT = 14
    const val M_RUG = 15
    const val M_RUG_D = 16
    const val M_RUG_LT = 17
    const val M_WOOD = 18
    const val M_WOOD_D = 19
    const val M_WOOD_DD = 20
    const val M_WOOD_LT = 21
    const val M_WOOD_HI = 22
    const val M_BAFFLE = 23
    const val M_CONE = 24
    const val M_CONE_D = 25
    const val M_CONE_HI = 26
    const val M_CAP = 27
    const val M_RING = 28
    const val M_METAL = 29
    const val M_METAL_HI = 30
    const val M_LED_OFF = 31
    const val M_LED_G = 32
    const val M_LED_A = 33
    const val M_LED_R = 34
    const val M_BK_S = 35
    const val M_BK_U = 36
    const val M_BK_A = 37
    const val M_BK_G = 38
    const val M_BK_P = 39
    const val M_BK_T = 40
    const val M_BK_C = 41
    const val M_BK_K = 42
    const val M_BK_D = 43
    const val M_BK_HI = 44
    const val M_SKY0 = 45
    const val M_SKY1 = 46
    const val M_SKY2 = 47
    const val M_MOON = 48
    const val M_MOON_D = 49
    const val M_STAR = 50
    const val M_STAR_D = 51
    const val M_BLD = 52
    const val M_BLD_F = 53
    const val M_BLD_W = 54
    const val M_CURTAIN = 55
    const val M_CURTAIN_D = 56
    const val M_CURTAIN_HI = 57
    const val M_SOFA = 58
    const val M_SOFA_D = 59
    const val M_SOFA_HI = 60
    const val M_PILLOW = 61
    const val M_PILLOW_D = 62
    const val M_BLANKET = 63
    const val M_BLANKET_D = 64
    const val M_BLANKET_HI = 65
    const val M_POLE = 66
    const val M_POLE_HI = 67
    const val M_SHADE = 68
    const val M_SHADE_D = 69
    const val M_SHADE_ON = 70
    const val M_SHADE_HOT = 71
    const val M_SHADE_RIM = 72
    const val M_BULB = 73
    const val M_BALL = 74
    const val M_BALL_D = 75
    const val M_BALL_HI = 76
    const val M_WIRE = 77
    const val M_DOT_P = 78
    const val M_DOT_T = 79
    const val M_DOT_A = 80
    const val M_DOT_C = 81
    const val M_WAVE_HI = 82
    const val M_WAVE = 83
    const val M_WAVE_D = 84
    const val M_LEAF = 85
    const val M_LEAF_D = 86
    const val M_LEAF_HI = 87
    const val M_STEM = 88
    const val M_POT = 89
    const val M_POT_HI = 90
    const val M_POT_D = 91
    const val M_SOIL = 92
    const val M_ART_FR = 93
    const val M_ART_FR_HI = 94
    const val M_ART_MAT = 95
    const val M_ART_SKY = 96
    const val M_ART_SKY2 = 97
    const val M_ART_SUN = 98
    const val M_ART_M1 = 99
    const val M_ART_M2 = 100
    const val M_ART_SEA = 101
    // Character materials (CHAR_FROM .. CHAR_TO)
    const val M_HAIR = 102
    const val M_HAIR_HI = 103
    const val M_SKIN = 104
    const val M_SKIN_D = 105
    const val M_EYE = 106
    const val M_CHEEK = 107
    const val M_MOUTH = 108
    const val M_SHIRT = 109
    const val M_SHIRT_D = 110
    const val M_STRIPE = 111
    const val M_PANTS = 112
    const val M_PANTS_D = 113
    const val M_SHOE = 114
    const val M_MOON_SKIN = 115
    const val M_MOON_SKIN_D = 116
    const val M_MOON_HAIR = 117
    const val M_MOON_EYE = 118
    const val M_OUTLINE = 119
    const val M_PHONE = 120
    const val M_PHONE_D = 121
    const val M_NB_HAIR = 122
    const val M_NB_SKIN = 123
    const val M_NB_SKIN_D = 124
    const val M_NB_SHIRT = 125
    const val M_NB_SHIRT_D = 126
    const val M_NB_STRIPE = 127
    const val M_NB_PANTS = 128
    const val M_NB_PANTS_D = 129
    const val M_NB_SHOE = 130
    // Neighbor room
    const val M_NB_WALL = 131
    const val M_NB_WALL_D = 132
    const val M_NB_TRIM = 133
    const val M_NB_FLOOR = 134
    const val M_NB_BED = 135
    const val M_NB_BED_HI = 136
    const val M_NB_SHEET = 137
    const val M_NB_LAMP = 138
    // SFX & dust
    const val M_DON = 139
    const val M_BURST = 140
    const val M_DUST = 141
    const val M_SWEAT = 142
    const val M_ZEE = 143
    const val M_BUBBLE = 144
    const val M_MOTE = 145

    const val NM = 146
    const val CHAR_FROM = M_HAIR
    const val CHAR_TO = M_NB_SHOE

    private val BAYER = intArrayOf(0, 8, 2, 10, 12, 4, 14, 6, 3, 11, 1, 9, 15, 7, 13, 5)
    fun bayerAt(px: Int, py: Int): Int = BAYER[((py and 3) shl 2) or (px and 3)]

    val paletteArgb = IntArray(13 * NT)
    val litTable = IntArray(NM * 8)
    val tintTable = IntArray(NM * 3 * 8)
    val glowOf = FloatArray(NM)

    val inkColor: Int

    private data class RampDef(val token: String, val turn: Float, val amount: Float)
    private data class MatDef(val ramp: Int, val tone: Float, val self: Int = 0, val glow: Float = 0f)

    init {
        val tokens = mapOf(
            "bg" to intArrayOf(0xe9, 0xe5, 0xee),
            "surface" to intArrayOf(0xa8, 0x70, 0x3f),
            "fg" to intArrayOf(0x23, 0x1a, 0x3f),
            "muted" to intArrayOf(0x6a, 0x80, 0xb4),
            "accent" to intArrayOf(0xff, 0x7b, 0x3a)
        )
        val labs = tokens.mapValues { (_, rgb) -> rgbToOklab(rgb[0], rgb[1], rgb[2]) }

        val ramps = listOf(
            RampDef("fg", 0f, 1f),        // RK
            RampDef("muted", 0f, 1f),     // RU
            RampDef("accent", 0f, 0.3f),  // RW
            RampDef("surface", 0f, 1f),   // RS
            RampDef("accent", 0f, 1.05f), // RA
            RampDef("surface", 82f, 0.95f), // RG
            RampDef("bg", 0f, 1f),        // RC
            RampDef("accent", -72f, 1.05f), // RP
            RampDef("accent", 148f, 1f),  // RT
            RampDef("accent", -72f, 0.6f), // LP
            RampDef("accent", 148f, 0.56f), // LT
            RampDef("accent", 0f, 0.62f), // LA
            RampDef("surface", 0f, 0.46f) // RN
        )

        ramps.forEachIndexed { rampIdx, def ->
            val src = labs.getValue(def.token)
            val a = src[1]
            val b = src[2]
            val angle = (def.turn * PI / 180.0).toFloat()
            val ca = cos(angle)
            val sa = sin(angle)
            TONES.forEachIndexed { step, lTone ->
                val diff = (lTone - 0.56f) / 0.38f
                val edge = 1f - 0.42f * diff * diff
                val labA = (a * ca - b * sa) * def.amount * edge
                val labB = (a * sa + b * ca) * def.amount * edge
                val rgb = labTone(lTone, labA, labB)
                val id = rampIdx * NT + step
                paletteArgb[id] = (0xFF shl 24) or (rgb[0] shl 16) or (rgb[1] shl 8) or rgb[2]
            }
        }

        val mats = Array(NM) { MatDef(RK, 0f, 1, 0f) }
        fun def(m: Int, r: Int, t: Number, s: Int = 0, g: Float = 0f) {
            mats[m] = MatDef(r, t.toFloat(), s, g)
        }
        def(M_NONE, RK, 0, 1, 0f)
        def(M_SLAB, RK, 0, 1, 0f)
        def(M_SLAB_LT, RK, 1, 1, 0f)
        def(M_CUT, RK, 2, 1, 0f)
        def(M_BRICK, RS, 1, 1, 0f)
        def(M_BRICK_LT, RS, 2, 1, 0f)
        def(M_WALL, RW, 6)
        def(M_WALL_D, RW, 5)
        def(M_WALL_HI, RW, 7)
        def(M_FRAME_SH, RW, 3)
        def(M_TRIM, RC, 6)
        def(M_TRIM_D, RC, 4)
        def(M_FLOOR, RS, 4)
        def(M_FLOOR_D, RS, 3)
        def(M_FLOOR_LT, RS, 5)
        def(M_RUG, RP, 4)
        def(M_RUG_D, RP, 3)
        def(M_RUG_LT, RC, 5)
        def(M_WOOD, RS, 3)
        def(M_WOOD_D, RS, 2)
        def(M_WOOD_DD, RS, 1)
        def(M_WOOD_LT, RS, 4)
        def(M_WOOD_HI, RS, 5)
        def(M_BAFFLE, RK, 1)
        def(M_CONE, RK, 2)
        def(M_CONE_D, RK, 0)
        def(M_CONE_HI, RK, 4)
        def(M_CAP, RU, 5)
        def(M_RING, RU, 3)
        def(M_METAL, RU, 4)
        def(M_METAL_HI, RC, 5)
        def(M_LED_OFF, RK, 2, 1, 0f)
        def(M_LED_G, RG, 7, 1, 0.5f)
        def(M_LED_A, RA, 6, 1, 0.6f)
        def(M_LED_R, RP, 6, 1, 0.7f)
        def(M_BK_S, RS, 5)
        def(M_BK_U, RU, 5)
        def(M_BK_A, RA, 5)
        def(M_BK_G, RG, 4)
        def(M_BK_P, RP, 4)
        def(M_BK_T, RT, 4)
        def(M_BK_C, RC, 6)
        def(M_BK_K, RK, 4)
        def(M_BK_D, RK, 2)
        def(M_BK_HI, RC, 7)
        def(M_SKY0, RK, 0, 1, 0f)
        def(M_SKY1, RK, 0, 1, 0f)
        def(M_SKY2, RK, 1, 1, 0.03f)
        def(M_MOON, RC, 7, 1, 0.6f)
        def(M_MOON_D, RC, 5, 1, 0.35f)
        def(M_STAR, RC, 6, 1, 0.3f)
        def(M_STAR_D, RU, 5, 1, 0.1f)
        def(M_BLD, RK, 1, 1, 0f)
        def(M_BLD_F, RK, 2, 1, 0f)
        def(M_BLD_W, RA, 6, 1, 0.3f)
        def(M_CURTAIN, RU, 5)
        def(M_CURTAIN_D, RU, 3)
        def(M_CURTAIN_HI, RU, 6)
        def(M_SOFA, RU, 4)
        def(M_SOFA_D, RU, 3)
        def(M_SOFA_HI, RU, 5)
        def(M_PILLOW, RP, 5)
        def(M_PILLOW_D, RP, 4)
        def(M_BLANKET, RA, 5)
        def(M_BLANKET_D, RA, 4)
        def(M_BLANKET_HI, RC, 6)
        def(M_POLE, RK, 3)
        def(M_POLE_HI, RU, 5)
        def(M_SHADE, RW, 5)
        def(M_SHADE_D, RW, 4)
        def(M_SHADE_ON, RA, 6, 1, 0.85f)
        def(M_SHADE_HOT, RA, 7, 1, 1.15f)
        def(M_SHADE_RIM, RA, 5, 1, 0.55f)
        def(M_BULB, RC, 7, 1, 1.3f)
        def(M_BALL, RC, 4)
        def(M_BALL_D, RU, 3)
        def(M_BALL_HI, RC, 7, 1, 1.1f)
        def(M_WIRE, RK, 2)
        def(M_DOT_P, RP, 7, 1, 0.34f)
        def(M_DOT_T, RT, 7, 1, 0.34f)
        def(M_DOT_A, RA, 7, 1, 0.34f)
        def(M_DOT_C, RC, 7, 1, 0.34f)
        def(M_WAVE_HI, RA, 7, 1, 0.95f)
        def(M_WAVE, RA, 6, 1, 0.7f)
        def(M_WAVE_D, RA, 4, 1, 0.34f)
        def(M_LEAF, RG, 5)
        def(M_LEAF_D, RG, 3)
        def(M_LEAF_HI, RG, 6)
        def(M_STEM, RG, 4)
        def(M_POT, RC, 5)
        def(M_POT_HI, RC, 6)
        def(M_POT_D, RC, 3)
        def(M_SOIL, RK, 1)
        def(M_ART_FR, RS, 2)
        def(M_ART_FR_HI, RS, 5)
        def(M_ART_MAT, RC, 6)
        def(M_ART_SKY, RP, 6)
        def(M_ART_SKY2, RA, 6)
        def(M_ART_SUN, RC, 7)
        def(M_ART_M1, RU, 4)
        def(M_ART_M2, RU, 2)
        def(M_ART_SEA, RT, 4)
        def(M_HAIR, RK, 2)
        def(M_HAIR_HI, RK, 4)
        def(M_SKIN, RN, 6)
        def(M_SKIN_D, RN, 5)
        def(M_EYE, RK, 0)
        def(M_CHEEK, RA, 6)
        def(M_MOUTH, RA, 3)
        def(M_SHIRT, RC, 6)
        def(M_SHIRT_D, RC, 4)
        def(M_STRIPE, RA, 5)
        def(M_PANTS, RU, 3)
        def(M_PANTS_D, RU, 2)
        def(M_SHOE, RC, 7)
        def(M_MOON_SKIN, RU, 5, 1, 0f)
        def(M_MOON_SKIN_D, RU, 3, 1, 0f)
        def(M_MOON_HAIR, RK, 1, 1, 0f)
        def(M_MOON_EYE, RK, 0, 1, 0f)
        def(M_OUTLINE, RK, 0, 1, 0f)
        def(M_PHONE, RA, 5)
        def(M_PHONE_D, RK, 3)
        def(M_NB_HAIR, RK, 3)
        def(M_NB_SKIN, RN, 5)
        def(M_NB_SKIN_D, RN, 4)
        def(M_NB_SHIRT, RT, 4)
        def(M_NB_SHIRT_D, RT, 3)
        def(M_NB_STRIPE, RT, 5)
        def(M_NB_PANTS, RK, 3)
        def(M_NB_PANTS_D, RK, 2)
        def(M_NB_SHOE, RU, 5)
        def(M_NB_WALL, RU, 4)
        def(M_NB_WALL_D, RU, 3)
        def(M_NB_TRIM, RC, 4)
        def(M_NB_FLOOR, RS, 3)
        def(M_NB_BED, RT, 3)
        def(M_NB_BED_HI, RT, 4)
        def(M_NB_SHEET, RC, 5)
        def(M_NB_LAMP, RC, 6, 1, 0.3f)
        def(M_DON, RC, 7, 1, 0.5f)
        def(M_BURST, RC, 7, 1, 0.6f)
        def(M_DUST, RC, 5)
        def(M_SWEAT, RT, 6, 1, 0f)
        def(M_ZEE, RU, 6, 1, 0.08f)
        def(M_BUBBLE, RU, 6, 1, 0.06f)
        def(M_MOTE, RA, 6, 1, 0f)

        val coneTints = intArrayOf(LP, LT, LA)
        for (m in 0 until NM) {
            val mat = mats[m]
            glowOf[m] = mat.glow
            val r = mat.ramp
            val t = mat.tone
            val self = mat.self != 0
            val person = m in CHAR_FROM..CHAR_TO
            for (lv in 0 until 8) {
                val id = when {
                    self -> pal(r, t)
                    lv == 0 -> pal(RK, t * 0.2f)
                    lv == 1 -> pal(RK, 0.4f + t * 0.36f)
                    lv == 2 -> pal(RU, t * 0.42f - 0.2f)
                    else -> pal(r, t - 6f + lv)
                }
                litTable[m * 8 + lv] = id
                for (ci in 0 until 3) {
                    val cRamp = coneTints[ci]
                    tintTable[(m * 3 + ci) * 8 + lv] = when {
                        self -> id
                        person -> pal(r, t - 5f + lv)
                        else -> pal(cRamp, t * 0.8f + (lv - 4f) * 0.62f + 0.3f)
                    }
                }
            }
        }

        inkColor = paletteArgb[pal(RK, 0f)]
    }

    private fun pal(ramp: Int, tone: Float): Int =
        ramp * NT + tone.roundToInt().coerceIn(0, NT - 1)

    private fun toLinear(c: Float): Float =
        if (c <= 0.04045f) c / 12.92f else ((c + 0.055f) / 1.055f).pow(2.4f)

    private fun toGamma(c: Float): Float =
        if (c <= 0.0031308f) c * 12.92f else 1.055f * c.pow(1f / 2.4f) - 0.055f

    private fun rgbToOklab(r8: Int, g8: Int, b8: Int): FloatArray {
        val r = toLinear(r8 / 255f)
        val g = toLinear(g8 / 255f)
        val b = toLinear(b8 / 255f)
        val l = Math.cbrt((0.4122214708f * r + 0.5363325363f * g + 0.0514459929f * b).toDouble()).toFloat()
        val m = Math.cbrt((0.2119034982f * r + 0.6806995451f * g + 0.1073969566f * b).toDouble()).toFloat()
        val s = Math.cbrt((0.0883024619f * r + 0.2817188376f * g + 0.6299787005f * b).toDouble()).toFloat()
        return floatArrayOf(
            0.2104542553f * l + 0.793617785f * m - 0.0040720468f * s,
            1.9779984951f * l - 2.428592205f * m + 0.4505937099f * s,
            0.0259040371f * l + 0.7827717662f * m - 0.808675766f * s
        )
    }

    private fun oklabToLinear(L: Float, a: Float, b: Float): FloatArray {
        val l = (L + 0.3963377774f * a + 0.2158037573f * b).pow(3)
        val m = (L - 0.1055613458f * a - 0.0638541728f * b).pow(3)
        val s = (L - 0.0894841775f * a - 1.291485548f * b).pow(3)
        return floatArrayOf(
            4.0767416621f * l - 3.3077115913f * m + 0.2309699292f * s,
            -1.2684380046f * l + 2.6097574011f * m - 0.3413193965f * s,
            -0.0041960863f * l - 0.7034186147f * m + 1.707614701f * s
        )
    }

    private fun labTone(L: Float, a: Float, b: Float): IntArray {
        var chroma = 1f
        for (i in 0 until 24) {
            val rgb = oklabToLinear(L, a * chroma, b * chroma)
            if (rgb[0] in -0.001f..1.001f && rgb[1] in -0.001f..1.001f && rgb[2] in -0.001f..1.001f) {
                return intArrayOf(
                    (toGamma(rgb[0].coerceIn(0f, 1f)) * 255f).roundToInt(),
                    (toGamma(rgb[1].coerceIn(0f, 1f)) * 255f).roundToInt(),
                    (toGamma(rgb[2].coerceIn(0f, 1f)) * 255f).roundToInt()
                )
            }
            chroma *= 0.9f
        }
        val gray = oklabToLinear(L, 0f, 0f)
        return intArrayOf(
            (toGamma(gray[0].coerceIn(0f, 1f)) * 255f).roundToInt(),
            (toGamma(gray[1].coerceIn(0f, 1f)) * 255f).roundToInt(),
            (toGamma(gray[2].coerceIn(0f, 1f)) * 255f).roundToInt()
        )
    }
}
