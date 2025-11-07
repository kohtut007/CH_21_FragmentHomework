package com.homework.ch_21_fragmenthomework

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

class SecondFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val edtName = view.findViewById<EditText>(R.id.edtNameSecond)
        val btnNext = view.findViewById<Button>(R.id.btnNextSecond)
        btnNext.setOnClickListener {
            val name = edtName.text.toString()
            val bundle = Bundle().apply { putString("name", name) }
            val third = ThirdFragment()
            third.arguments = bundle
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, third)
                .addToBackStack(null)
                .commit()
        }
    }
}

