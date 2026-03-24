package com.example.frag

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment

class InputFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_input, container, false)

        val edtMa = view.findViewById<EditText>(R.id.edtMa)
        val edtTen = view.findViewById<EditText>(R.id.edtTen)
        val radioGroup = view.findViewById<RadioGroup>(R.id.radioGroup)
        val chkGame = view.findViewById<CheckBox>(R.id.chkGame)
        val chkMusic = view.findViewById<CheckBox>(R.id.chkMusic)
        val btnGui = view.findViewById<Button>(R.id.btnGui)
        val btnTinh = view.findViewById<Button>(R.id.btnTinh)

        btnGui.setOnClickListener {
            val ma = edtMa.text.toString()
            val ten = edtTen.text.toString()

            val gioiTinh = when (radioGroup.checkedRadioButtonId) {
                R.id.radNam -> "Nam"
                R.id.radNu -> "Nữ"
                else -> "Chưa chọn"
            }

            val soThich = mutableListOf<String>()
            if (chkGame.isChecked) soThich.add("Game")
            if (chkMusic.isChecked) soThich.add("Music")

            val bundle = Bundle()
            bundle.putString("ma", ma)
            bundle.putString("ten", ten)
            bundle.putString("gioitinh", gioiTinh)
            bundle.putString("sothich", soThich.joinToString(", "))

            val fragment = ResultFragment()
            fragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.frameLayout, fragment)
                .addToBackStack(null)
                .commit()
        }

        btnTinh.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.frameLayout, TinhFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}