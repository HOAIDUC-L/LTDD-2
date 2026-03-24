package com.example.frag

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment

class TinhFragment : Fragment() {

    fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_tinh, container, false)

        val edt = view.findViewById<EditText>(R.id.edtDay)
        val btn = view.findViewById<Button>(R.id.btnTinh)
        val txt = view.findViewById<TextView>(R.id.txtKQ)

        btn.setOnClickListener {
            val arr = edt.text.toString().split(" ").map { it.toInt() }

            val primes = arr.filter { isPrime(it) }

            val avg = if (primes.isNotEmpty())
                primes.average()
            else 0.0

            txt.text = "TBC số nguyên tố = $avg"
        }

        return view
    }
}