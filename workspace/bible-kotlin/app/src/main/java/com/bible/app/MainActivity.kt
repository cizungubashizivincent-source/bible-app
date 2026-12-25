package com.bible.app

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

data class Verse(val number: Int, val text: String)
data class Chapter(val number: Int, val verses: List<Verse>)
data class Book(val name: String, val chapters: List<Chapter>)

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerBooks: Spinner
    private lateinit var spinnerChapters: Spinner
    private lateinit var tvPassageTitle: TextView
    private lateinit var tvVersesContent: TextView
    private lateinit var btnPrev: Button
    private lateinit var btnNext: Button
    private lateinit var btnTheme: Button

    private val bible = listOf(
        Book("Genèse", listOf(
            Chapter(1, listOf(
                Verse(1, "Au commencement, Dieu créa les cieux et la terre."),
                Verse(2, "La terre était informe et vide: il y avait des ténèbres à la surface de l'abîme."),
                Verse(3, "Dieu dit: Que la lumière soit! Et la lumière fut.")
            )),
            Chapter(2, listOf(
                Verse(1, "Ainsi furent achevés les cieux et la terre, et toute leur armée."),
                Verse(2, "Dieu acheva au septième jour son œuvre, qu'il avait faite.")
            ))
        )),
        Book("Psaumes", listOf(
            Chapter(23, listOf(
                Verse(1, "L'Eternel est mon berger: je ne manquerai de rien."),
                Verse(2, "Il me fait reposer dans de verts pâturages, Il me dirige près des eaux paisibles.")
            ))
        )),
        Book("Jean", listOf(
            Chapter(1, listOf(
                Verse(1, "Au commencement était la Parole, et la Parole était avec Dieu, and la Parole était Dieu."),
                Verse(2, "Elle était au commencement avec Dieu.")
            ))
        ))
    )

    private var currentBookIndex = 0
    private var currentChapterIndex = 0
    private var isDarkMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerBooks = findViewById(R.id.spinnerBooks)
        spinnerChapters = findViewById(R.id.spinnerChapters)
        tvPassageTitle = findViewById(R.id.tvPassageTitle)
        tvVersesContent = findViewById(R.id.tvVersesContent)
        btnPrev = findViewById(R.id.btnPrev)
        btnNext = findViewById(R.id.btnNext)
        btnTheme = findViewById(R.id.btnTheme)

        setupSpinners()
        displayChapter()

        btnPrev.setOnClickListener { navigateChapter(-1) }
        btnNext.setOnClickListener { navigateChapter(1) }
        btnTheme.setOnClickListener { toggleTheme() }
    }

    private fun setupSpinners() {
        val bookNames = bible.map { it.name }
        val bookAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, bookNames)
        spinnerBooks.adapter = bookAdapter

        spinnerBooks.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                currentBookIndex = position
                currentChapterIndex = 0
                updateChapterSpinner()
                displayChapter()
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        spinnerChapters.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                currentChapterIndex = position
                displayChapter()
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun updateChapterSpinner() {
        val chapters = bible[currentBookIndex].chapters.map { "Chapitre ${it.number}" }
        val chapterAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, chapters)
        spinnerChapters.adapter = chapterAdapter
    }

    private fun displayChapter() {
        val book = bible[currentBookIndex]
        val chapter = book.chapters[currentChapterIndex]

        tvPassageTitle.text = "${book.name} ${chapter.number}"
        
        val sb = StringBuilder()
        for (v in chapter.verses) {
            sb.append("(${v.number}) ${v.text}\n\n")
        }
        tvVersesContent.text = sb.toString().trim()
    }

    private fun navigateChapter(direction: Int) {
        val book = bible[currentBookIndex]
        if (currentChapterIndex + direction in book.chapters.indices) {
            currentChapterIndex += direction
            spinnerChapters.setSelection(currentChapterIndex)
            displayChapter()
        } else if (currentBookIndex + direction in bible.indices) {
            currentBookIndex += direction
            currentChapterIndex = 0
            spinnerBooks.setSelection(currentBookIndex)
            updateChapterSpinner()
            displayChapter()
        }
    }

    private fun toggleTheme() {
        isDarkMode = !isDarkMode
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            btnTheme.text = "☀️"
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            btnTheme.text = "🌙"
        }
    }
}
