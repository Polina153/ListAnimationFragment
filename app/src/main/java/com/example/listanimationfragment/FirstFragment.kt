package com.example.listanimationfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.DrawableRes
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.listanimationfragment.FirstFragment.MyAdapter.MyRecyclerViewHolder
import com.example.listanimationfragment.MainActivity.Companion.SECOND_FRAGMENT


class FirstFragment : Fragment() {

    data class It(val text: String, @DrawableRes val img: Int)

    private val dataList = listOf(
        It("Item 1", R.drawable.flower3),
        It("Item 2", R.drawable.flower4),
        It("Item 3", R.drawable.flower5),
        It("Item 4", R.drawable.flower6),
        It("Item 5", R.drawable.flower7),
        It("Item 6", R.drawable.flower8)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_first, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recyclerView = view.findViewById<RecyclerView>(R.id.rcv)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        /*recyclerView.adapter = MyAdapter(dataList) { imageView, textView, position ->
            // Handle item click here, for example:
            //val item = dataList[position]
            // Do something with item, imageView, textView
        }*/
    }

    inner class MyAdapter(
        private val items: List<It>,
        private val itemClick: (ImageView, TextView, Int) -> Unit
    ) : RecyclerView.Adapter<MyRecyclerViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyRecyclerViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item,
                    parent,
                    false
                ) // replace item_layout with your item XML layout
            return MyRecyclerViewHolder(view, itemClick)
        }

        override fun onBindViewHolder(holder: MyRecyclerViewHolder, position: Int) {
            holder.bing(items[position])
        }

        override fun getItemCount(): Int = items.size

        inner class MyRecyclerViewHolder(
            private val view: View,
            private val itemOnClick: (ImageView, TextView, Int) -> Unit
        ) : RecyclerView.ViewHolder(view) {

            fun bing(item: It) {

                val textView = view.findViewById<TextView>(R.id.title)
                val imageView = view.findViewById<ImageView>(R.id.imageView)

                textView.text = item.text
                imageView.setImageDrawable(
                    ContextCompat.getDrawable(view.context, item.img)
                )

                view.setOnClickListener {
                    imageView.transitionName = getString(R.string.image_transition_name)
                    textView.transitionName = getString(R.string.text_transition_name)
                    itemOnClick.invoke(imageView, textView, adapterPosition)
                    showSecondFragment(imageView, textView, getAbsoluteAdapterPosition())
                }

            }
        }
    }

    fun showSecondFragment(image: ImageView, textView: TextView, id: Int) {
        requireFragmentManager().beginTransaction().apply {
            addToBackStack(SECOND_FRAGMENT)
            //Первый вариант:
            addSharedElement(image, getString(R.string.image_transition_name))
            addSharedElement(textView, getString(R.string.text_transition_name))
            setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out,
                android.R.anim.slide_in_left,
                android.R.anim.slide_out_right
            )
            replace(R.id.container, SecondFragment.newInstance(id), SECOND_FRAGMENT)
            commit()
        }
    }

}