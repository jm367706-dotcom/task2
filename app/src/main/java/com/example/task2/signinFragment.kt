package com.example.task2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.task2.databinding.FragmentSigninBinding

class signinFragment : Fragment() {
    private lateinit var binding: FragmentSigninBinding
    override fun onCreateView(
        inflater: LayoutInflater,container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentSigninBinding.inflate(inflater, container,false)
        events()
        return binding.root
    }

    private fun events(){
        binding.tvSignUp.setOnClickListener {
            findNavController().navigate(R.id.action_signinFragment_to_signUpFragment)
        }
        binding.signinButton.setOnClickListener {
            findNavController().navigate(R.id.nav_to_home)
        }
    }
}