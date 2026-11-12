package com.example.resident

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import kotlin.math.abs
import kotlin.math.min
import kotlin.math.sin

/**
 * Shared Canvas renderer for the @Lattice_Node slider pill bezel, recessed glass track,
 * crisp pixel room scene, and dynamic liquid-glass optical magnifying lens.
 *
 * Pre-caches paints, shaders, paths, and matrices inside [RenderCache] so 60-120fps
 * rendering in both Compose and the Home Screen Widget runs with near-zero GC churn.
 */
object ResidentSliderDrawer {

    data class Metrics(
        val width: Float,
        val height: Float,
        val pillLeft: Float,
        val pillTop: Float,
        val pillWidth: Float,
        val pillHeight: Float,
        val cornerRadius: Float,
        val bezel: Float,
        val winLeft: Float,
        val winTop: Float,
        val winWidth: Float,
        val winHeight: Float,
        val winCornerRadius: Float,
        val lensCenterX: Float,
        val lensCenterY: Float,
        val lensHalfX: Float,
        val lensHalfY: Float,
        val lensRadius: Float,
        val travel: Float,
        val minThumbX: Float,
        val maxThumbX: Float
    )

    class RenderCache {
        var lastWidth = -1f
        var lastHeight = -1f

        // Static geometry cached per (width, height)
        var pillHeight = 0f
        var pillWidth = 0f
        var pillLeft = 0f
        var pillTop = 0f
        var cornerRadius = 0f
        var bezel = 0f
        var winLeft = 0f
        var winTop = 0f
        var winWidth = 0f
        var winHeight = 0f
        var winCornerRadius = 0f
        var travel = 1f
        var minThumbX = 0f
        var maxThumbX = 0f
        var pixelScaleX = 1f
        var pixelScaleY = 1f

        val pillRect = RectF()
        val winRect = RectF()
        val winSheenRect = RectF()
        val winPath = Path()

        val bezelPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val rimPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
        val inkPaint = Paint().apply { color = ResidentPalette.inkColor }
        val worldPaint = Paint().apply {
            isFilterBitmap = false
            isDither = false
        }
        val innerOverhangPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val glassSheenPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val innerBorderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = 0x80120C22.toInt()
        }

        // Dynamic lens cache (rebuilt only when halfX / halfY change noticeably during stretch/lift)
        var lastLensHalfX = -1f
        var lastLensHalfY = -1f
        var cachedLensRadius = 0f
        val lensRect = RectF()
        val shadowRect = RectF()
        val topReflRect = RectF()
        val poolRect = RectF()
        val lensPath = Path()

        val shadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0x6E120C22.toInt() }
        val edgeDepthPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val topReflPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val poolPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val glassRimPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }

        val baseMatrix = Matrix()
        val magMatrix = Matrix()

        fun ensureSize(width: Float, height: Float) {
            if (width == lastWidth && height == lastHeight) return
            lastWidth = width
            lastHeight = height
            lastLensHalfX = -1f
            lastLensHalfY = -1f

            val pillRatio = 3.2f
            pillHeight = min(width / pillRatio, height * 0.86f).coerceAtLeast(24f)
            pillWidth = pillHeight * pillRatio
            pillLeft = (width - pillWidth) * 0.5f
            pillTop = (height - pillHeight) * 0.5f
            cornerRadius = pillHeight * 0.5f

            bezel = pillHeight * 0.068f
            winLeft = pillLeft + bezel
            winTop = pillTop + bezel
            winWidth = (pillWidth - bezel * 2f).coerceAtLeast(10f)
            winHeight = (pillHeight - bezel * 2f).coerceAtLeast(10f)
            winCornerRadius = (cornerRadius - bezel).coerceAtLeast(2f)

            travel = (pillWidth - pillHeight).coerceAtLeast(1f)
            minThumbX = pillLeft + pillHeight * 0.5f
            maxThumbX = pillLeft + pillWidth - pillHeight * 0.5f
            pixelScaleX = winWidth / ResidentWorld.CORE_W.toFloat()
            pixelScaleY = winHeight / ResidentWorld.CORE_H.toFloat()

            pillRect.set(pillLeft, pillTop, pillLeft + pillWidth, pillTop + pillHeight)
            winRect.set(winLeft, winTop, winLeft + winWidth, winTop + winHeight)
            winSheenRect.set(winRect.left, winRect.top, winRect.right, winRect.top + winHeight * 0.45f)
            winPath.reset()
            winPath.addRoundRect(winRect, winCornerRadius, winCornerRadius, Path.Direction.CW)

            bezelPaint.shader = LinearGradient(
                0f, pillTop, 0f, pillTop + pillHeight,
                intArrayOf(0xFF2B2147.toInt(), 0xFF1A132F.toInt(), 0xFF110C22.toInt()),
                floatArrayOf(0f, 0.38f, 1f),
                Shader.TileMode.CLAMP
            )

            rimPaint.strokeWidth = (pillHeight * 0.016f).coerceAtLeast(1.2f)
            rimPaint.shader = LinearGradient(
                0f, pillTop, 0f, pillTop + pillHeight,
                intArrayOf(0x55E9E5EE.toInt(), 0x226A80B4.toInt(), 0x440B0816.toInt()),
                floatArrayOf(0f, 0.5f, 1f),
                Shader.TileMode.CLAMP
            )

            innerOverhangPaint.shader = LinearGradient(
                0f, winTop, 0f, winTop + winHeight,
                intArrayOf(0x66140E26.toInt(), 0x00140E26, 0x00140E26, 0x33140E26.toInt()),
                floatArrayOf(0f, 0.16f, 0.85f, 1f),
                Shader.TileMode.CLAMP
            )

            glassSheenPaint.shader = LinearGradient(
                0f, winTop, 0f, winTop + winHeight * 0.45f,
                0x1FE9E5EE.toInt(), 0x00E9E5EE,
                Shader.TileMode.CLAMP
            )

            innerBorderPaint.strokeWidth = (pillHeight * 0.014f).coerceAtLeast(1f)
            glassRimPaint.strokeWidth = (pillHeight * 0.018f).coerceAtLeast(1.4f)
        }

        fun ensureLens(hx: Float, hy: Float) {
            if (abs(hx - lastLensHalfX) < 0.25f && abs(hy - lastLensHalfY) < 0.25f) return
            lastLensHalfX = hx
            lastLensHalfY = hy
            cachedLensRadius = min(hx, hy)

            lensRect.set(-hx, -hy, hx, hy)
            lensPath.reset()
            lensPath.addRoundRect(lensRect, cachedLensRadius, cachedLensRadius, Path.Direction.CW)

            edgeDepthPaint.shader = RadialGradient(
                0f, 0f,
                maxOf(hx, hy) * 1.05f,
                intArrayOf(0x00000000, 0x0A140E26, 0x5A140E26),
                floatArrayOf(0f, 0.72f, 1f),
                Shader.TileMode.CLAMP
            )

            topReflRect.set(-hx * 0.68f, -hy * 0.86f, hx * 0.62f, -hy * 0.44f)
            topReflPaint.shader = LinearGradient(
                0f, topReflRect.top, 0f, topReflRect.bottom,
                0x52FFFFFF, 0x00FFFFFF,
                Shader.TileMode.CLAMP
            )

            poolRect.set(-hx * 0.72f, hy * 0.58f, hx * 0.72f, hy * 0.92f)
            poolPaint.shader = LinearGradient(
                0f, poolRect.top, 0f, poolRect.bottom,
                0x00E9E5EE, 0x38E9E5EE,
                Shader.TileMode.CLAMP
            )

            glassRimPaint.shader = LinearGradient(
                -hx, -hy, hx * 0.9f, hy,
                intArrayOf(0xE8FFFFFF.toInt(), 0x33231A3F, 0x88E9E5EE.toInt()),
                floatArrayOf(0f, 0.52f, 1f),
                Shader.TileMode.CLAMP
            )
        }
    }

    private val defaultCache = object : ThreadLocal<RenderCache>() {
        override fun initialValue(): RenderCache = RenderCache()
    }

    fun computeMetrics(
        width: Float,
        height: Float,
        normalizedX: Float = 0.5f,
        stretch: Float = 0f,
        lift: Float = 0f
    ): Metrics {
        val pillRatio = 3.2f
        val pillHeight = min(width / pillRatio, height * 0.86f).coerceAtLeast(24f)
        val pillWidth = pillHeight * pillRatio
        val pillLeft = (width - pillWidth) * 0.5f
        val pillTop = (height - pillHeight) * 0.5f
        val cornerRadius = pillHeight * 0.5f

        val bezel = pillHeight * 0.068f
        val winLeft = pillLeft + bezel
        val winTop = pillTop + bezel
        val winWidth = (pillWidth - bezel * 2f).coerceAtLeast(10f)
        val winHeight = (pillHeight - bezel * 2f).coerceAtLeast(10f)
        val winCornerRadius = (cornerRadius - bezel).coerceAtLeast(2f)

        val clampedStretch = stretch.coerceIn(-0.5f, 1.2f)
        val grow = 1f + 0.03f * lift
        val lensHalfX = pillHeight * 0.36f * grow * (1f + 0.26f * clampedStretch)
        val lensHalfY = pillHeight * 0.52f * grow * (1f - 0.09f * clampedStretch)
        val lensRadius = min(lensHalfX, lensHalfY)

        val travel = (pillWidth - pillHeight).coerceAtLeast(1f)
        val minThumbX = pillLeft + pillHeight * 0.5f
        val maxThumbX = pillLeft + pillWidth - pillHeight * 0.5f
        val lensCenterX = minThumbX + normalizedX.coerceIn(0f, 1f) * travel
        val lensCenterY = height * 0.5f - lift * pillHeight * 0.02f

        return Metrics(
            width = width,
            height = height,
            pillLeft = pillLeft,
            pillTop = pillTop,
            pillWidth = pillWidth,
            pillHeight = pillHeight,
            cornerRadius = cornerRadius,
            bezel = bezel,
            winLeft = winLeft,
            winTop = winTop,
            winWidth = winWidth,
            winHeight = winHeight,
            winCornerRadius = winCornerRadius,
            lensCenterX = lensCenterX,
            lensCenterY = lensCenterY,
            lensHalfX = lensHalfX,
            lensHalfY = lensHalfY,
            lensRadius = lensRadius,
            travel = travel,
            minThumbX = minThumbX,
            maxThumbX = maxThumbX
        )
    }

    /**
     * Converts a horizontal touch/click coordinate inside [width] into an exact 0..100 volume step
     * without allocating a [Metrics] object.
     */
    fun percentFromX(touchX: Float, width: Float, height: Float): Int {
        val pillRatio = 3.2f
        val pillHeight = min(width / pillRatio, height * 0.86f).coerceAtLeast(24f)
        val pillWidth = pillHeight * pillRatio
        val pillLeft = (width - pillWidth) * 0.5f
        val travel = (pillWidth - pillHeight).coerceAtLeast(1f)
        val minThumbX = pillLeft + pillHeight * 0.5f
        val maxThumbX = pillLeft + pillWidth - pillHeight * 0.5f
        val clamped = touchX.coerceIn(minThumbX, maxThumbX)
        val norm = (clamped - minThumbX) / travel
        return kotlin.math.round(norm * 100f).toInt().coerceIn(0, 100)
    }

    /**
     * Draws the full resident slider onto an Android [Canvas] with zero external white halo
     * and minimal per-frame allocations using [cache].
     */
    fun drawSlider(
        canvas: Canvas,
        world: ResidentWorld,
        width: Float,
        height: Float,
        cache: RenderCache = defaultCache.get()!!
    ) {
        if (width <= 4f || height <= 4f) return

        cache.ensureSize(width, height)

        // 1. Sleek dark studio bezel (no white shade/aura outside the pill)
        canvas.drawRoundRect(cache.pillRect, cache.cornerRadius, cache.cornerRadius, cache.bezelPaint)
        canvas.drawRoundRect(cache.pillRect, cache.cornerRadius, cache.cornerRadius, cache.rimPaint)

        // 2. Recessed glass track window containing the crisp pixel world
        val pixelScaleX = cache.pixelScaleX
        val pixelScaleY = cache.pixelScaleY
        val worldLeft = cache.winLeft - ResidentWorld.OX * pixelScaleX + world.shiftX * pixelScaleX
        val worldTop = cache.winTop - ResidentWorld.OY * pixelScaleY + world.shiftY * pixelScaleY

        canvas.save()
        canvas.clipPath(cache.winPath)

        canvas.drawRect(cache.winRect, cache.inkPaint)

        cache.baseMatrix.setScale(pixelScaleX, pixelScaleY)
        cache.baseMatrix.postTranslate(worldLeft, worldTop)
        canvas.drawBitmap(world.bitmap, cache.baseMatrix, cache.worldPaint)

        canvas.drawRect(cache.winRect, cache.innerOverhangPaint)
        canvas.drawRect(cache.winSheenRect, cache.glassSheenPaint)
        canvas.restore()

        canvas.drawRoundRect(cache.winRect, cache.winCornerRadius, cache.winCornerRadius, cache.innerBorderPaint)

        // 3. Liquid-Glass Optical Lens Thumb (drawn in lens-centered coordinates so shaders stay cached!)
        val clampedStretch = world.stretch.coerceIn(-0.5f, 1.2f)
        val grow = 1f + 0.03f * world.lift
        val lensHalfX = cache.pillHeight * 0.36f * grow * (1f + 0.26f * clampedStretch)
        val lensHalfY = cache.pillHeight * 0.52f * grow * (1f - 0.09f * clampedStretch)

        cache.ensureLens(lensHalfX, lensHalfY)

        val wobbleX = if (world.wobble > 0.002f) {
            world.wobble * cache.pillHeight * 0.008f * sin(world.anim * 11f)
        } else 0f
        val baseCenterX = cache.minThumbX + world.x.coerceIn(0f, 1f) * cache.travel
        val lensCx = baseCenterX + wobbleX
        val lensCy = height * 0.5f - world.lift * cache.pillHeight * 0.02f

        canvas.save()
        canvas.translate(lensCx, lensCy)

        // Lens cast shadow on bezel/window
        val shadowOffY = cache.pillHeight * (0.045f + 0.035f * world.lift)
        cache.shadowRect.set(cache.lensRect)
        cache.shadowRect.offset(0f, shadowOffY)
        canvas.drawRoundRect(cache.shadowRect, cache.cachedLensRadius, cache.cachedLensRadius, cache.shadowPaint)

        // Magnified scene inside lens (1.24x + 0.03 * lift)
        canvas.save()
        canvas.clipPath(cache.lensPath)

        canvas.drawRoundRect(cache.lensRect, cache.cachedLensRadius, cache.cachedLensRadius, cache.bezelPaint)

        val mag = 1.24f + 0.03f * world.lift
        val magScaleX = pixelScaleX * mag
        val magScaleY = pixelScaleY * mag

        val focusWorldX = (lensCx - cache.winLeft) / pixelScaleX + ResidentWorld.OX
        val focusWorldY = (lensCy - cache.winTop) / pixelScaleY + ResidentWorld.OY
        val magTransX = -focusWorldX * magScaleX + world.shiftX * magScaleX
        val magTransY = -focusWorldY * magScaleY + world.shiftY * magScaleY

        cache.magMatrix.setScale(magScaleX, magScaleY)
        cache.magMatrix.postTranslate(magTransX, magTransY)
        canvas.drawBitmap(world.bitmap, cache.magMatrix, cache.worldPaint)

        canvas.drawRoundRect(cache.lensRect, cache.cachedLensRadius, cache.cachedLensRadius, cache.edgeDepthPaint)
        canvas.drawOval(cache.topReflRect, cache.topReflPaint)
        canvas.drawOval(cache.poolRect, cache.poolPaint)

        canvas.restore()

        canvas.drawRoundRect(cache.lensRect, cache.cachedLensRadius, cache.cachedLensRadius, cache.glassRimPaint)
        canvas.restore()
    }

    /**
     * Renders the slider into a newly allocated Bitmap of [width] x [height] for Home Screen Widget.
     */
    fun renderSliderBitmap(
        world: ResidentWorld,
        width: Int,
        height: Int,
        cache: RenderCache = defaultCache.get()!!
    ): Bitmap {
        val out = Bitmap.createBitmap(width.coerceAtLeast(64), height.coerceAtLeast(24), Bitmap.Config.ARGB_8888)
        renderSliderIntoBitmap(world, out, cache)
        return out
    }

    /**
     * Renders the slider into an existing reusable [Bitmap] (zero allocation during widget animations).
     */
    fun renderSliderIntoBitmap(
        world: ResidentWorld,
        target: Bitmap,
        cache: RenderCache = defaultCache.get()!!
    ) {
        target.eraseColor(Color.TRANSPARENT)
        val canvas = Canvas(target)
        drawSlider(canvas, world, target.width.toFloat(), target.height.toFloat(), cache)
    }

    /**
     * Renders a crystal-clear, glossy liquid-glass bubble button with either '-' or '+' in the center
     * for the left/right edges of the 4x1 Home Screen Widget.
     */
    fun renderGlossyBubbleBitmap(isPlus: Boolean, sizePx: Int = 144): Bitmap {
        val size = sizePx.coerceAtLeast(48)
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)

        val cx = size * 0.5f
        val cy = size * 0.5f
        val radius = size * 0.41f

        val dropShadow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx, cy + radius * 0.14f, radius * 1.15f,
                intArrayOf(0x480E0B1A, 0x180E0B1A, 0x000E0B1A),
                floatArrayOf(0.55f, 0.85f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawCircle(cx, cy + radius * 0.12f, radius * 1.12f, dropShadow)

        val glassBody = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx - radius * 0.25f, cy - radius * 0.28f, radius * 1.35f,
                intArrayOf(0x38FFFFFF, 0x22DCE8FF, 0x3A1A1530, 0x58120E24),
                floatArrayOf(0f, 0.45f, 0.82f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawCircle(cx, cy, radius, glassBody)

        val innerEdge = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = (size * 0.045f).coerceAtLeast(2f)
            shader = RadialGradient(
                cx, cy, radius,
                intArrayOf(0x00FFFFFF, 0x00FFFFFF, 0x44FFFFFF, 0x80FFFFFF.toInt()),
                floatArrayOf(0f, 0.72f, 0.90f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawCircle(cx, cy, radius - innerEdge.strokeWidth * 0.5f, innerEdge)

        val clipPath = Path().apply { addCircle(cx, cy, radius, Path.Direction.CW) }
        canvas.save()
        canvas.clipPath(clipPath)

        val topSpec = RectF(
            cx - radius * 0.62f,
            cy - radius * 0.88f,
            cx + radius * 0.62f,
            cy - radius * 0.12f
        )
        val topSpecPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, topSpec.top, 0f, topSpec.bottom,
                0xAAFFFFFF.toInt(), 0x08FFFFFF,
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawOval(topSpec, topSpecPaint)

        val glintPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xD8FFFFFF.toInt()
        }
        canvas.save()
        canvas.rotate(-28f, cx - radius * 0.36f, cy - radius * 0.48f)
        canvas.drawOval(
            RectF(
                cx - radius * 0.56f,
                cy - radius * 0.56f,
                cx - radius * 0.16f,
                cy - radius * 0.40f
            ),
            glintPaint
        )
        canvas.restore()

        val caustic = RectF(
            cx - radius * 0.58f,
            cy + radius * 0.36f,
            cx + radius * 0.58f,
            cy + radius * 0.92f
        )
        val causticPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, caustic.top, 0f, caustic.bottom,
                0x00FFFFFF, 0x62E9F2FF,
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawOval(caustic, causticPaint)

        canvas.restore()

        val outerRim = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = (size * 0.022f).coerceAtLeast(1.5f)
            shader = LinearGradient(
                cx - radius * 0.6f, cy - radius, cx + radius * 0.6f, cy + radius,
                intArrayOf(0xF0FFFFFF.toInt(), 0x45FFFFFF, 0xA8DCE6FF.toInt()),
                floatArrayOf(0f, 0.52f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawCircle(cx, cy, radius, outerRim)

        val strokeW = (size * 0.075f).coerceAtLeast(4f)
        val halfBar = radius * 0.38f

        val glyphShadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0x70120E24
            strokeCap = Paint.Cap.ROUND
            strokeWidth = strokeW + 2.5f
        }
        val glyphPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFAFFFFFF.toInt()
            strokeCap = Paint.Cap.ROUND
            strokeWidth = strokeW
        }

        canvas.drawLine(cx - halfBar, cy + 1.5f, cx + halfBar, cy + 1.5f, glyphShadowPaint)
        if (isPlus) {
            canvas.drawLine(cx, cy - halfBar + 1.5f, cx, cy + halfBar + 1.5f, glyphShadowPaint)
        }

        canvas.drawLine(cx - halfBar, cy, cx + halfBar, cy, glyphPaint)
        if (isPlus) {
            canvas.drawLine(cx, cy - halfBar, cx, cy + halfBar, glyphPaint)
        }

        return bmp
    }
}
