package com.example.canvasimplementation

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(MyView(this))

    }
}

class MyView(context: Context) : View(context) {
    private val paint = Paint()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        paint.color = Color.YELLOW
        canvas.drawCircle(400f, 400f, 200f, paint)

        paint.color = Color.BLACK
        canvas.drawCircle(330f, 350f, 20f, paint)
        canvas.drawCircle(470f, 350f, 20f, paint)

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 10f
        canvas.drawArc(
            300f, 350f, 500f, 500f,
            0f, 180f, false, paint
        )


    }
}
