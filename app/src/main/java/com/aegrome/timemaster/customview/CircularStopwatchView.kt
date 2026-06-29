package com.aegrome.timemaster.customview

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

class CircularStopwatchView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val backgroundPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 35f
        color = Color.parseColor("#374151")
    }

    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 35f
        strokeCap = Paint.Cap.ROUND
        color = Color.parseColor("#3B82F6")
    }

    private val markerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.DKGRAY
        strokeWidth = 6f
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
        textSize = 80f
        typeface = Typeface.DEFAULT_BOLD
    }

    private var elapsedTime: Long = 0L

    fun setElapsedTime(time: Long) {
        elapsedTime = time
        invalidate()
    }

    fun getFormattedTime(): String {

        val minutes =
            (elapsedTime / 60000).toInt()

        val seconds =
            ((elapsedTime % 60000) / 1000).toInt()

        val centiseconds =
            ((elapsedTime % 1000) / 10).toInt()

        return String.format(
            "%02d:%02d:%02d",
            minutes,
            seconds,
            centiseconds
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centerX = width / 2f
        val centerY = height / 2f

        val radius =
            min(width, height) / 2f - 40f

        val rect = RectF(
            centerX - radius,
            centerY - radius,
            centerX + radius,
            centerY + radius
        )

        canvas.drawArc(
            rect,
            0f,
            360f,
            false,
            backgroundPaint
        )

        val progress =
            ((elapsedTime % 60000L)
                .toFloat() / 60000f) * 360f

        canvas.drawArc(
            rect,
            -90f,
            progress,
            false,
            progressPaint
        )

        drawMarkers(
            canvas,
            centerX,
            centerY,
            radius
        )

        canvas.drawText(
            getFormattedTime(),
            centerX,
            centerY + 20f,
            textPaint
        )
    }

    private fun drawMarkers(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        radius: Float
    ) {

        for (i in 0 until 4) {

            val angle =
                Math.toRadians(
                    (i * 90.0) - 90
                )

            val startX =
                (cx + cos(angle) * (radius - 20))
                    .toFloat()

            val startY =
                (cy + sin(angle) * (radius - 20))
                    .toFloat()

            val endX =
                (cx + cos(angle) * radius)
                    .toFloat()

            val endY =
                (cy + sin(angle) * radius)
                    .toFloat()

            canvas.drawLine(
                startX,
                startY,
                endX,
                endY,
                markerPaint
            )
        }
    }
}