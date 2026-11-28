package com.artspace

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var currentIndex = 0

    private lateinit var imageView: ImageView
    private lateinit var textTitle: TextView
    private lateinit var textAuthor: TextView
    private lateinit var buttonPrev: Button
    private lateinit var buttonNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageArtwork)
        textTitle = findViewById(R.id.textTitle)
        textAuthor = findViewById(R.id.textAuthor)
        buttonPrev = findViewById(R.id.buttonPrev)
        buttonNext = findViewById(R.id.buttonNext)

        currentIndex = savedInstanceState?.getInt(KEY_INDEX) ?: 0

        buttonPrev.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                updateUi()
            }
        }

        buttonNext.setOnClickListener {
            if (currentIndex < ArtworkRepository.artworks.lastIndex) {
                currentIndex++
                updateUi()
            }
        }

        updateUi()
    }

    private fun updateUi() {
        val artwork = ArtworkRepository.artworks[currentIndex]

        imageView.setImageResource(artwork.imageRes)

        textTitle.text = getString(artwork.titleRes)
        textAuthor.text = getString(artwork.authorRes)

        buttonPrev.isEnabled = currentIndex > 0
        buttonNext.isEnabled = currentIndex < ArtworkRepository.artworks.lastIndex
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_INDEX, currentIndex)
    }

    companion object {
        private const val KEY_INDEX = "current_index"
    }
}