package edu.group.learning_contract

import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.viewpager2.widget.ViewPager2

class MainActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var adapter: StudentAdapter
    private lateinit var studentList: List<Student>
    private lateinit var dotsLayout: LinearLayout
    private lateinit var dots: Array<TextView?>

    override fun onCreate(savedInstanceState: Bundle?) {
        // Install splash screen
        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewPager = findViewById(R.id.viewPager)
        dotsLayout = findViewById(R.id.dotsLayout)

        // Initialize your student list
        studentList = listOf(
            Student(R.drawable.img1, "Erwin Gaspay", "BSIT - WebTech", "Baguio", "...", "...", "...", "...", "..."),
            Student(R.drawable.img2, "Raja Rane Mandapat", "BSIT - WebTech", "Baguio", "...", "...", "...", "...", "..."),
            Student(R.drawable.img3, "Joshua Saysayen", "BSIT - WebTech", "Baguio", "...", "...", "...", "...", "..."),
            Student(R.drawable.img4, "Leonard Jr. Sabado Damong", "BSIT - WebTech", "Baguio", "...", "...", "...", "...", "...")
        )

        // Adapter setup
        adapter = StudentAdapter(studentList)
        viewPager.adapter = adapter

        // Optional: page transformer
        viewPager.setPageTransformer(RotatePageTransformer())

        // Setup infinite scroll start position (if you want infinite effect)
        val startPosition = Int.MAX_VALUE / 2 - (Int.MAX_VALUE / 2) % studentList.size
        viewPager.setCurrentItem(startPosition, false)

        // Dots indicators
        if (studentList.isNotEmpty()) {
            setupDots(studentList.size, 0)
        }

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val actualPosition = position % studentList.size
                setupDots(studentList.size, actualPosition)
            }
        })
    }

    private fun setupDots(count: Int, currentPosition: Int) {
        dots = arrayOfNulls(count)
        dotsLayout.removeAllViews()

        for (i in 0 until count) {
            dots[i] = TextView(this).apply {
                text = "●"
                textSize = 18f
                setTextColor(if (i == currentPosition) Color.BLACK else Color.GRAY)
            }
            dotsLayout.addView(dots[i])
        }
    }
}
