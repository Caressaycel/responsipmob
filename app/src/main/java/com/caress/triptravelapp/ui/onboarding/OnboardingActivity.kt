package com.caress.triptravelapp.ui.onboarding

import android.content.Intent
import android.os.*
import android.view.MotionEvent
import android.view.View
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.R
import com.caress.triptravelapp.ui.home.HomeActivity

class OnboardingActivity : AppCompatActivity() {

    private lateinit var swipeContainer: View
    private lateinit var iconSwipe: View

    private var downX = 0f
    private var maxSwipe = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        swipeContainer = findViewById(R.id.swipeContainer)
        iconSwipe = findViewById(R.id.iconSwipe)

        swipeContainer.post {
            maxSwipe = swipeContainer.width - iconSwipe.width - 24f
        }

        swipeContainer.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    downX = event.rawX
                    true
                }

                MotionEvent.ACTION_MOVE -> {
                    val moveX = event.rawX - downX
                    if (moveX in 0f..maxSwipe) {
                        iconSwipe.translationX = moveX
                    }
                    true
                }

                MotionEvent.ACTION_UP -> {
                    if (iconSwipe.translationX > maxSwipe * 0.6f) {
                        vibrateSuccess()
                        goToHome()
                    } else {
                        iconSwipe.animate()
                            .translationX(0f)
                            .setDuration(200)
                            .start()
                    }
                    true
                }

                else -> false
            }
        }
    }

    private fun vibrateSuccess() {
        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(
                    50,
                    VibrationEffect.DEFAULT_AMPLITUDE
                )
            )
        } else {
            vibrator.vibrate(50)
        }
    }

    private fun goToHome() {
        startActivity(Intent(this, HomeActivity::class.java))

        overridePendingTransition(
            R.anim.slide_in_right,
            R.anim.fade_out
        )

        finish()
    }

}
