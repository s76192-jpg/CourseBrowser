package my.edu.umt.coursebrowser

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import my.edu.umt.coursebrowser.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CourseViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d("LC_Detail", "onCreateView")
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("LC_Detail", "onViewCreated")
        viewModel.selected.observe(viewLifecycleOwner) { course ->
            binding.textDetail.text = if (course == null) {
                getString(R.string.select_course)
            } else {
                "${course.code}\n${course.name}\n${getString(R.string.credit_hours, course.credits)}"
            }
        }
        binding.btnClear.setOnClickListener {
            viewModel.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("LC_Detail", "onDestroyView")
        _binding = null
    }
}
