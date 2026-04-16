package com.example.myapplication
// Code généré à l’aide de ChatGPT
// Description : aide à la création d’un écran Splash avec délai et navigation vers MainActivity


import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

/*
* Activivte Splash affiche au demarage de lapplication
* affichage de lecran demarrage pendant 3 secondes avant delancer MAinActivity
*/
@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    private val handler = Handler(Looper.getMainLooper())
    private var isActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //affichage de l'ecran de demarrage de slash
        setContentView(R.layout.activity_splash)
//attente 3secondes avant changement d'ecran
        handler.postDelayed({
            //verifie si l'activité est toujours active
            if (isActive) {
                startActivity(Intent(this, MainActivity::class.java))
                finish()//ferme le splash screen
            }
        }, 3000)
    }

    override fun onDestroy() {
        super.onDestroy()
        //indique que l'activite n'est plus active
        isActive = false
        //suprimme les callbacks en attente
        handler.removeCallbacksAndMessages(null)
    }
}