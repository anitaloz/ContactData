package com.example.contactdata

import android.content.Intent
import android.health.connect.datatypes.units.Length
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider

/* закоментированное -- вариант только с viewModel*/
class ChangeActivity : AppCompatActivity() {

    //private val mainViewModel = ViewModelProvider.getSharedViewModel()
    private lateinit var buttonBack: Button
    private lateinit var editName: EditText
    private lateinit var editSurName: EditText
    private lateinit var editFathersName: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_change)
        buttonBack=findViewById<Button>(R.id.back)
        buttonBack.setOnClickListener {
            buttonBackClick(buttonBack)
        }
        editName=findViewById<EditText>(R.id.nameEditText)
        editSurName=findViewById<EditText>(R.id.surnameEditText)
        editFathersName=findViewById<EditText>(R.id.fathersNameEditText)
//        mainViewModel.surname.observe(this) { surname ->
//            if (surname != editSurName.text.toString()) {
//                editSurName.setText(surname)
//            }
//        }
//        mainViewModel.name.observe(this) { name ->
//            if (name != editName.text.toString()) {
//                editName.setText(name)
//            }
//        }
//        mainViewModel.fathersName.observe(this) { fathersName ->
//            if (fathersName != editFathersName.text.toString()) {
//                editFathersName.setText(fathersName)
//            }
//        }
        if(intent!=null) {
            editSurName.setText(intent.getStringExtra("SURNAME"))
            editName.setText(intent.getStringExtra("NAME"))
            editFathersName.setText(intent.getStringExtra("FATHERSNAME"))
        }
    }

    fun buttonBackClick(view: View)
    {
        if (editName.text.isNotBlank() && editSurName.text.isNotBlank() && editFathersName.text.isNotBlank() && editName.text!=null && editSurName.text!=null && editFathersName.text!=null) {
            val changeIntent = Intent(this, MainActivity::class.java).apply {
                putExtra("SURNAME", editSurName.text.toString().trim())
                putExtra("NAME", editName.text.toString().trim())
                putExtra("FATHERSNAME", editFathersName.text.toString().trim())
            }
            Log.d("MainActivity", "${editSurName.text}")
            startActivity(changeIntent)
//            mainViewModel.setSurname(editSurName.text.toString().trim())
//            mainViewModel.setName(editName.text.toString().trim())
//            mainViewModel.setFathersName(editFathersName.text.toString().trim())
//            val changeIntent = Intent(this, MainActivity::class.java)
//            startActivity(changeIntent)
        }
        else {
            Toast.makeText(this, "Введите данные", Toast.LENGTH_SHORT).show()
        }

    }
}