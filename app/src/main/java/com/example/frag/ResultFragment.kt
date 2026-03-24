package com.example.frag

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_result, container, false)

        val txt = view.findViewById<TextView>(R.id.txtResult)
        val btnBack = view.findViewById<Button>(R.id.btnBack)

        val ma = arguments?.getString("ma")
        val ten = arguments?.getString("ten")
        val gt = arguments?.getString("gioitinh")
        val st = arguments?.getString("sothich")

        txt.text = "Mã: $ma\nTên: $ten\nGiới tính: $gt\nSở thích: $st"

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        return view
    }
}