package edu.temple.helloworldapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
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

        //we are telling it that there's a Button view object and to find the Button view based on the
        //id passed as an argument. They're generic classes
        //R stands for resources and is an automatically defined class that allows you to access resources
        //in ur code
        findViewById<Button>(R.id.button).setOnClickListener {
            //when the button by that specific id is clicked, change the textView to the specific
            //string below
            findViewById<TextView>(R.id.textView).text = "You clicked the button :D"
        }
    }
}