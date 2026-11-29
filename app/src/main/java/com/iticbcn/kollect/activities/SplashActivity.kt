package com.iticbcn.kollect.activities

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.OvershootInterpolator
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.iticbcn.kollect.R

/**
 * Mostra el logotip amb una animació abans d'obrir la pantalla d'inici de sessió.
 */
class SplashActivity : AppCompatActivity() {
    private var logoAnimator: Animator? = null
    private var hasOpenedMain = false

    override fun onCreate(savedInstanceState: Bundle?) {
        val preferences = getSharedPreferences(PREFERENCES_NAME, MODE_PRIVATE)
        AppCompatDelegate.setDefaultNightMode(
            if (preferences.getBoolean(DARK_MODE_KEY, false)) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val logo = findViewById<View>(R.id.splashLogo)
        logo.scaleX = INITIAL_LOGO_SCALE
        logo.scaleY = INITIAL_LOGO_SCALE

        logoAnimator = AnimatorSet().apply {
            duration = LOGO_ANIMATION_DURATION
            interpolator = OvershootInterpolator(0.7f)
            playTogether(
                ObjectAnimator.ofFloat(logo, View.SCALE_X, INITIAL_LOGO_SCALE, 1f),
                ObjectAnimator.ofFloat(logo, View.SCALE_Y, INITIAL_LOGO_SCALE, 1f)
            )
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    if (!hasOpenedMain && !isFinishing && !isDestroyed) {
                        hasOpenedMain = true
                        startActivity(Intent(this@SplashActivity, MainActivity::class.java))
                        finish()
                        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    }
                }
            })
            start()
        }
    }

    override fun onDestroy() {
        logoAnimator?.cancel()
        logoAnimator = null
        super.onDestroy()
    }

    companion object {
        private const val PREFERENCES_NAME = "kollect_preferences"
        private const val DARK_MODE_KEY = "dark_mode"
        private const val INITIAL_LOGO_SCALE = 0.05f
        private const val LOGO_ANIMATION_DURATION = 2200L
    }
}
