package com.aegrome.timemaster.customview

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class SandglassView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private var progress = 0f

    private val framePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.DKGRAY
        style = Paint.Style.STROKE
        strokeWidth = 8f
    }

    private val sandPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#D4AF37")
        style = Paint.Style.FILL
    }

    fun setProgress(value: Float) {
        progress = value.coerceIn(0f, 1f)
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()

        val centerX = w / 2f

        val topY = 30f
        val middleY = h / 2f
        val bottomY = h - 30f

        val topGlass = Path().apply {
            moveTo(60f, topY)
            lineTo(w - 60f, topY)
            lineTo(centerX, middleY)
            close()
        }

        val bottomGlass = Path().apply {
            moveTo(centerX, middleY)
            lineTo(w - 60f, bottomY)
            lineTo(60f, bottomY)
            close()
        }

        canvas.drawPath(topGlass, framePaint)
        canvas.drawPath(bottomGlass, framePaint)

        drawTopSand(canvas, w, h)
        drawBottomSand(canvas, w, h)

        if (progress in 0.01f..0.99f) {
            canvas.drawLine(
                centerX,
                middleY - 15f,
                centerX,
                middleY + 15f,
                sandPaint
            )
        }
    }

    private fun drawTopSand(
        canvas: Canvas,
        w: Float,
        h: Float
    ) {

        val centerX = w / 2f
        val middleY = h / 2f

        val remaining = 1f - progress

        val maxWidth = (w / 2f) - 70f

        val sandWidth = maxWidth * remaining

        val sandHeight =
            (middleY - 50f) * remaining

        val path = Path()

        path.moveTo(
            centerX - sandWidth,
            middleY - sandHeight
        )

        path.lineTo(
            centerX + sandWidth,
            middleY - sandHeight
        )

        path.lineTo(
            centerX,
            middleY
        )

        path.close()

        canvas.drawPath(path, sandPaint)
    }

    private fun drawBottomSand(
        canvas: Canvas,
        w: Float,
        h: Float
    ) {

        val centerX = w / 2f
        val middleY = h / 2f
        val bottomY = h - 40f

        val maxWidth = (w / 2f) - 70f

        val sandWidth = maxWidth * progress

        val sandHeight =
            (bottomY - middleY - 20f) * progress

        val path = Path()

        path.moveTo(
            centerX - sandWidth,
            bottomY
        )

        path.lineTo(
            centerX + sandWidth,
            bottomY
        )

        path.lineTo(
            centerX,
            bottomY - sandHeight
        )

        path.close()

        canvas.drawPath(path, sandPaint)
    }
}