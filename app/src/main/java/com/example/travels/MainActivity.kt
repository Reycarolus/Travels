package com.example.travels

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import android.widget.ImageSwitcher
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var imageSwitcher: ImageSwitcher
    private lateinit var recyclerView: RecyclerView
    private lateinit var imageAdapter: ImageAdapter

    // Lista de imágenes (asegúrate de tenerlas en tu carpeta res/drawable).
    private val imageList = listOf(
        R.drawable.image1,
        R.drawable.image2,
        R.drawable.image3,
        R.drawable.image4,
        R.drawable.image5,
        R.drawable.image6,
        R.drawable.image7,
        R.drawable.image8,
        R.drawable.image9,
        R.drawable.image10
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Travels"

        // 1. Inicializar las vistas
        imageSwitcher = findViewById(R.id.imageSwitcher)
        recyclerView = findViewById(R.id.recyclerView)

        // 2. Configurar el ImageSwitcher
        setupImageSwitcher()

        // 3. Configurar el RecyclerView
        setupRecyclerView()

        // 4. Mostrar la primera imagen por defecto en el ImageSwitcher
        if (imageList.isNotEmpty()) {
            imageSwitcher.setImageResource(imageList[0])
        }
    }

    private fun setupImageSwitcher() {
        // Establece la "fábrica" que crea los ImageView para el ImageSwitcher.
        imageSwitcher.setFactory {
            val imageView = ImageView(applicationContext)
            imageView.scaleType = ImageView.ScaleType.FIT_CENTER
            imageView.layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
            imageView
        }

        // Define las animaciones de entrada y salida.
        val inAnimation = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        val outAnimation = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)
        imageSwitcher.inAnimation = inAnimation
        imageSwitcher.outAnimation = outAnimation
    }

    private fun setupRecyclerView() {
        // Crea y configura el LinearLayoutManager horizontal.
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerView.layoutManager = layoutManager

        // Crea el adaptador y define la acción al hacer clic.
        imageAdapter = ImageAdapter(imageList) { imageResId ->
            // Al hacer clic, actualiza la imagen en el ImageSwitcher.
            imageSwitcher.setImageResource(imageResId)
        }

        recyclerView.adapter = imageAdapter
    }
}
