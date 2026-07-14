package com.example.pdfmodifier.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pdfmodifier.databinding.ActivityMainBinding
import com.example.pdfmodifier.viewmodel.PdfViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: PdfViewModel
    private val PICK_PDF_REQUEST = 1
    private val PICK_MULTIPLE_PDFS = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(PdfViewModel::class.java)

        setupUI()
        setupListeners()
        observeViewModel()
    }

    private fun setupUI() {
        binding.recyclerViewPdfs.layoutManager = LinearLayoutManager(this)
    }

    private fun setupListeners() {
        binding.fabAddPdf.setOnClickListener {
            showActionDialog()
        }
    }

    private fun showActionDialog() {
        val options = arrayOf("View PDF", "Merge PDFs", "Split PDF")
        MaterialAlertDialogBuilder(this)
            .setTitle("Select Action")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> openPdfPicker(PICK_PDF_REQUEST)
                    1 -> openMultiplePdfPicker()
                    2 -> openPdfPicker(PICK_PDF_REQUEST)
                }
            }
            .show()
    }

    private fun openPdfPicker(requestCode: Int) {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "application/pdf"
        }
        startActivityForResult(intent, requestCode)
    }

    private fun openMultiplePdfPicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "application/pdf"
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
        }
        startActivityForResult(intent, PICK_MULTIPLE_PDFS)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK) return

        when (requestCode) {
            PICK_PDF_REQUEST -> {
                data?.data?.let { uri ->
                    val intent = Intent(this, PdfViewerActivity::class.java).apply {
                        putExtra("pdf_uri", uri.toString())
                    }
                    startActivity(intent)
                }
            }
            PICK_MULTIPLE_PDFS -> {
                data?.clipData?.let { clipData ->
                    val uris = mutableListOf<Uri>()
                    for (i in 0 until clipData.itemCount) {
                        uris.add(clipData.getItemAt(i).uri)
                    }
                    viewModel.mergePdfs(uris)
                }
            }
        }
    }

    private fun observeViewModel() {
        viewModel.recentPdfs.observe(this) { pdfs ->
            // Update UI with recent PDFs
        }
    }
}