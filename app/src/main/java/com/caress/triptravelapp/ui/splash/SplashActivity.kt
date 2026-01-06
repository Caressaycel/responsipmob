package com.caress.triptravelapp.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.R
import com.caress.triptravelapp.ui.onboarding.OnboardingActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(
                this@SplashActivity,
                OnboardingActivity::class.java
            )
            startActivity(intent)
            finish()
        }, 2000)
    }
}
