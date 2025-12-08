package com.example.dz_2910
import android.content.Context
import androidx.fragment.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.dz_2910.databinding.FragmentContentBinding

class ContentFragment : Fragment(R.layout.fragment_content) {
    private var _binding: FragmentContentBinding? = null // nullable ссылка
    // Эта property валидна только между onCreateView и onDestroyView
    private val binding get() = _binding!! // безопасный геттер
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentContentBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val navController = findNavController()
        val button = binding.confirmButton
        val usernameField = binding.userNameField
        val passwordField = binding.passwordField
        usernameField.editText?.setText(readStringFromPrefs(context, "username"))
        button.setOnClickListener {
            if (passwordField?.editText?.text.toString() == "1231")
            {
                navController.navigate(R.id.action_contentFragment_to_secondFragment)
            }
            else {
                Toast.makeText(requireContext(), "Пароль 1231", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        val usernameField = binding.userNameField
        saveStringToPrefs(context, "username", usernameField.editText?.text.toString())
    }
}
fun saveStringToPrefs(context: Context?, key: String, value: String) {
    val sharedPreferences = context?.getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
    val editor = sharedPreferences?.edit()
    editor?.putString(key, value)
    editor?.apply() // или editor.commit() для синхронного сохранения
}

fun readStringFromPrefs(context: Context?, key: String, defaultValue: String = "null"): String {
    val sharedPreferences = context?.getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
    return sharedPreferences?.getString(key, defaultValue) ?: defaultValue

}
