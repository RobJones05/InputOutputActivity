package com.example.inputoutputactivity

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    enum class Languages {
        ENGLISH,
        NDEBELE,
        PEDI,
        SOTHO,
        SWATI,
        TSONGA,
        TSWANA,
        VENDA,
        XHOSA,
        ZULU,
        AFRIKAANS

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // added values
        val clickBtn = findViewById<Button>(R.id.clickBtn)
        val welcomeTxt = findViewById<TextView>(R.id.DisplayTxt)
        val nameTxtField = findViewById<EditText>(R.id.editName)
        val langSpin = findViewById<Spinner>(R.id.languageSpin)

        // set up spinner options
        val languageSpinner = findViewById<Spinner>(R.id.languageSpin)
        languageSpinner.adapter = ArrayAdapter<MainActivity.Languages>(this,
            android.R.layout.simple_list_item_1, Languages.values()
        )

        val zuluSwitch = findViewById<Switch>(R.id.zuluSwitch)
        clickBtn?.setOnClickListener{
            var greeting: String = ""
            var name = nameTxtField.text.toString()
            var language = languageSpinner.selectedItem as Languages
            when (language){
                Languages.ZULU -> greeting = "Sawubona, $name"
                else -> greeting = "Greetings, $name"
            }
            var age =20
//            if (zuluSwitch.isChecked) {
//                greeting = "Sawubona, ${nameTxtField.text}!"
//            } else {
//                if ((nameTxtField.text.toString() == "Bob" ||
//                    nameTxtField.text.toString() == "Bobby")
//                    && age > 20) {
//                    greeting = "Yo, ${welcomeTxt.text}!"
//                } else {
//                greeting = "Greetings, ${nameTxtField.text}!"
//            }
//            welcomeTxt.text = greeting
//            }
//        }
//
//
//        //
//        clickBtn?.setOnClickListener {
//            Toast.makeText(this@MainActivity,
//                "Button clicked", Toast.LENGTH_LONG).show()
//
//            welcomeTxt.text = "Welcome ${nameTxtField.text}"
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun findViewById(id: Any, clickBtn: Any) {}
}