package edu.temple.helloworldapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        //must have the line below
        super.onCreate(savedInstanceState)
        //function referenced a view and displays it as the user interface screen
        //basically also necessary
        setContentView(R.layout.activity_main)

        //start writing below this comment, not between the above code

    }
}