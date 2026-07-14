package com.example.pdfmodifier.ui

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.pdfmodifier.databinding.ActivityPdfViewerBinding
import com.example.pdfmodifier.viewmodel.PdfViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class PdfViewerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPdfViewerBinding
    private lateinit var viewModel: PdfViewModel
    private var currentPageIndex = 0
    private var totalPages = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPdfViewerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(PdfViewModel::class.java)

        val pdfUriString = intent.getStringExtra("pdf_uri")
        if (pdfUriString != null) {
            val pdfUri = Uri.parse(pdfUriString)
            setupViewer(pdfUri)
        }
    }

    private fun setupViewer(pdfUri: Uri) {
        viewModel.loadPdf(pdfUri)
        setupUI()
        setupListeners()
        observeViewModel()
    }

    private fun setupUI() {
        // Initialize page display and controls
    }

    private fun setupListeners() {
        binding.btnPreviousPage.setOnClickListener {
            if (currentPageIndex > 0) {
                currentPageIndex--
                updatePageDisplay()
            }
        }

        binding.btnNextPage.setOnClickListener {
            if (currentPageIndex < totalPages - 1) {
                currentPageIndex++
                updatePageDisplay()
            }
        }

        binding.btnZoomIn.setOnClickListener {
            Toast.makeText(this, "Zoom In", Toast.LENGTH_SHORT).show()
        }

        binding.btnZoomOut.setOnClickListener {
            Toast.makeText(this, "Zoom Out", Toast.LENGTH_SHORT).show()
        }

        binding.btnRotate.setOnClickListener {
            showRotateDialog()
        }

        binding.btnAnnotate.setOnClickListener {
            val intent = android.content.Intent(this, PdfEditorActivity::class.java)
            startActivity(intent)
        }

        binding.btnExport.setOnClickListener {
            viewModel.exportPdf()
            Toast.makeText(this, "PDF Exported", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showRotateDialog() {
        val options = arrayOf("90° Clockwise", "90° Counter-Clockwise", "180°")
        MaterialAlertDialogBuilder(this)
            .setTitle("Rotate Page")
            .setItems(options) { _, which ->
                viewModel.rotatePage(currentPageIndex, which)
                updatePageDisplay()
            }
            .show()
    }

    private fun updatePageDisplay() {
        binding.textPageIndicator.text = "${currentPageIndex + 1} / $totalPages"
        // Display current page
    }

    private fun observeViewModel() {
        viewModel.currentPdfPages.observe(this) { pages ->
            totalPages = pages.size
            updatePageDisplay()
        }

        viewModel.loadingState.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) {
                android.view.View.VISIBLE
            } else {
                android.view.View.GONE
            }
        }
    }
}