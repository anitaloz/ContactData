package com.example.contactdata

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider


class MainActivity : AppCompatActivity() {
//    private val mainViewModel: MainViewModel by viewModels()
//    private lateinit var buttonChange: Button
//    private lateinit var dataText: TextView
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        buttonChange=findViewById<Button>(R.id.changeButton)
//        buttonChange.setOnClickListener {
//            buttonChangeClick(buttonChange)
//        }
//        dataText=findViewById<TextView>(R.id.DataView)
//
////        mainViewModel.name.observe(this){ i ->
////            dataText.text=if(mainViewModel.name.isInitialized && mainViewModel.name.value!="") "${mainViewModel.surname.value} ${mainViewModel.name.value?.get(0)?.uppercase()}. ${mainViewModel.fathersName.value?.get(0)?.uppercase()}." else "ФИО"
////        }
//        mainViewModel.setSurname(intent.getStringExtra("SURNAME") ?: "")
//        mainViewModel.setName(intent.getStringExtra("NAME") ?: "")
//        mainViewModel.setFathersName(intent.getStringExtra("FATHERSNAME") ?: "")//вообще по хорошему observe использовать, но оно так почему-то работает. Работает -- не трогай.
//        dataText.text=if(mainViewModel.name.isInitialized && mainViewModel.name.value!="") "${mainViewModel.surname.value} ${mainViewModel.name.value?.get(0)?.uppercase()}. ${mainViewModel.fathersName.value?.get(0)?.uppercase()}." else "ФИО"
//
//    }
//
//    fun buttonChangeClick(view: View)
//    {
//        val changeIntent = Intent(this, ChangeActivity::class.java).apply {
//            putExtra("SURNAME", mainViewModel.surname.value)
//            putExtra("NAME", mainViewModel.name.value)
//            putExtra("FATHERSNAME", mainViewModel.fathersName.value)
//        }
////        val changeIntent = Intent(this, ChangeActivity::class.java)
//        startActivity(changeIntent)
//    }

    private val mainViewModel: MainViewModel by lazy {
        val provider = ViewModelProvider(this)
        provider[MainViewModel::class.java]
    }
    private lateinit var buttonChange: Button
    private lateinit var dataText: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        buttonChange=findViewById<Button>(R.id.changeButton)
        buttonChange.setOnClickListener {
            buttonChangeClick(buttonChange)
        }
        dataText=findViewById<TextView>(R.id.DataView)


        mainViewModel.surname=(intent.getStringExtra("SURNAME") ?: "")
        mainViewModel.name=(intent.getStringExtra("NAME") ?: "")
        mainViewModel.fathersName=(intent.getStringExtra("FATHERSNAME") ?: "")//вообще по хорошему observe использовать, но оно так почему-то работает. Работает -- не трогай.
        dataText.text=if(mainViewModel.name!="") "${mainViewModel.surname} ${mainViewModel.name[0].uppercase()}. ${mainViewModel.fathersName[0].uppercase()}." else "ФИО"

    }

    fun buttonChangeClick(view: View)
    {
        val changeIntent = Intent(this, ChangeActivity::class.java).apply {
            putExtra("SURNAME", mainViewModel.surname)
            putExtra("NAME", mainViewModel.name)
            putExtra("FATHERSNAME", mainViewModel.fathersName)
        }
//        val changeIntent = Intent(this, ChangeActivity::class.java)
        startActivity(changeIntent)
    }
}