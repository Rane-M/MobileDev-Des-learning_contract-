package edu.group.learning_contract

import android.view.View
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs

class RotatePageTransformer : ViewPager2.PageTransformer {
    override fun transformPage(page: View, position: Float) {
        page.apply {
            val rotation = position * -30f // adjust for stronger/weaker rotation
            pivotX = width * 0.5f
            pivotY = height.toFloat()
            rotationY = rotation

            alpha = if (abs(position) <= 1) 1f else 0f
        }
    }
}