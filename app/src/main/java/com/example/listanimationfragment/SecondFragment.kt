package com.example.listanimationfragment

import android.os.Bundle
import android.transition.TransitionInflater
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.listanimationfragment.FlowerObject.flowerList

class SecondFragment : Fragment() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sharedElementEnterTransition = TransitionInflater.from(requireContext())
            .inflateTransition(R.transition.grid_transition)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title = view.findViewById<TextView>(R.id.title)
        val image = view.findViewById<ImageView>(R.id.imageView)

        val flowerId = arguments?.getInt(ID, 0) ?: 0

        image.setImageDrawable(
            ContextCompat.getDrawable(requireContext(), flowerList[flowerId].img)
        )
        title.text = flowerList[flowerId].text
    }

    companion object {
        private const val ID = "ID"

        fun newInstance(id: Int): SecondFragment {
            val args = Bundle()
            args.putInt(ID, id)
            val fragment = SecondFragment()
            fragment.arguments = args
            return fragment
        }
    }
}