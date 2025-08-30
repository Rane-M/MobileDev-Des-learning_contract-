package edu.group.learning_contract

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayoutMediator
import edu.group.learning_contract.databinding.StudentPageBinding

class StudentAdapter(private val studentList: List<Student>) :
    RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: StudentPageBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(student: Student) {
            binding.studentImage.setImageResource(student.imageRes)
            binding.studentName.text = student.name

            // Tab titles
            val tabTitles = listOf("Motivation", "Hindrances", "Goals", "Expectations", "Contribution")
            val tabContents = listOf(
                student.motivation,
                student.hindrances,
                student.goals,
                student.expectations,
                student.contribution
            )

            // Inner ViewPager2 adapter
            val tabAdapter = TabPagerAdapter(tabContents)
            binding.tabViewPager.adapter = tabAdapter

            // Ensure inner ViewPager2 fills parent
            binding.tabViewPager.layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT

            // Connect TabLayout with inner ViewPager2
            TabLayoutMediator(binding.tabLayout, binding.tabViewPager) { tab, position ->
                tab.text = tabTitles[position]
            }.attach()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = StudentPageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        // Ensure outer page fills ViewPager2
        binding.root.layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT
        binding.root.layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        if (studentList.isEmpty()) return

        val actualItemCount = studentList.size
        val studentToBind: Student = when (position) {
            0 -> studentList[actualItemCount - 1] // phantom start
            actualItemCount + 1 -> studentList[0] // phantom end
            else -> studentList[position - 1]
        }
        holder.bind(studentToBind)
    }

    override fun getItemCount(): Int {
        return if (studentList.isEmpty()) 0 else studentList.size + 2
    }
}
