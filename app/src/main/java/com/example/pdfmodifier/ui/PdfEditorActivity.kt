package com.example.pdfmodifier.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.pdfmodifier.databinding.ActivityPdfEditorBinding
import com.example.pdfmodifier.viewmodel.PdfViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class PdfEditorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPdfEditorBinding
    private lateinit var viewModel: PdfViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPdfEditorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(PdfViewModel::class.java)

        setupListeners()
    }

    private fun setupListeners() {
        binding.btnAddText.setOnClickListener {
            showAddTextDialog()
        }

        binding.btnAddHighlight.setOnClickListener {
            Toast.makeText(this, "Highlight Mode Enabled", Toast.LENGTH_SHORT).show()
        }

        binding.btnAddAnnotation.setOnClickListener {
            Toast.makeText(this, "Annotation Mode Enabled", Toast.LENGTH_SHORT).show()
        }

        binding.btnDeletePage.setOnClickListener {
            showDeletePageDialog()
        }

        binding.btnExtractPages.setOnClickListener {
            showExtractPagesDialog()
        }

        binding.btnSave.setOnClickListener {
            viewModel.saveEditedPdf()
            Toast.makeText(this, "PDF Saved Successfully", Toast.LENGTH_SHORT).show()
            finish()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun showAddTextDialog() {
        val input = android.widget.EditText(this)
        MaterialAlertDialogBuilder(this)
            .setTitle("Add Text")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->
                val text = input.text.toString()
                viewModel.addTextToPdf(text)
                Toast.makeText(this, "Text Added", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeletePageDialog() {
        val input = android.widget.EditText(this)
        input.hint = "Enter page number"
        MaterialAlertDialogBuilder(this)
            .setTitle("Delete Page")
            .setView(input)
            .setPositiveButton("Delete") { _, _ ->
                val pageNumber = input.text.toString().toIntOrNull() ?: return@setPositiveButton
                viewModel.deletePageFromPdf(pageNumber - 1)
                Toast.makeText(this, "Page Deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showExtractPagesDialog() {
        val input = android.widget.EditText(this)
        input.hint = "Enter page ranges (e.g., 1-5, 10)"
        MaterialAlertDialogBuilder(this)
            .setTitle("Extract Pages")
            .setView(input)
            .setPositiveButton("Extract") { _, _ ->
                val ranges = input.text.toString()
                viewModel.extractPages(ranges)
                Toast.makeText(this, "Pages Extracted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}