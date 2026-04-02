package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.MainActivity

/*
* Activivte Splash affiche au demarage de lapplication
* affichage de lecran demarrage pendant 3 secondes avant delancer MAinActivity
*/
@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //affichage de l'ecran de demarrage de slash
        setContentView(R.layout.activity_splash)
//attente 3secondes avant changement d'ecran
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 3000)
    }
}