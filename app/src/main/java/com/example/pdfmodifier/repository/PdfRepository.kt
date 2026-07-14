package com.example.pdfmodifier.repository

import android.net.Uri
import com.example.pdfmodifier.models.PdfDocument
import com.example.pdfmodifier.models.PdfPage
import com.example.pdfmodifier.services.PdfService

class PdfRepository {

    private val pdfService = PdfService()

    suspend fun loadPdfPages(uri: Uri): List<PdfPage> {
        return pdfService.loadPdfPages(uri)
    }

    suspend fun mergePdfs(uris: List<Uri>) {
        pdfService.mergePdfs(uris)
    }

    suspend fun rotatePage(pageIndex: Int, rotation: Int) {
        pdfService.rotatePage(pageIndex, rotation)
    }

    suspend fun addTextToPdf(text: String) {
        pdfService.addTextToPdf(text)
    }

    suspend fun deletePageFromPdf(pageIndex: Int) {
        pdfService.deletePageFromPdf(pageIndex)
    }

    suspend fun extractPages(ranges: String) {
        pdfService.extractPages(ranges)
    }

    suspend fun exportPdf() {
        pdfService.exportPdf()
    }

    suspend fun saveEditedPdf() {
        pdfService.saveEditedPdf()
    }

    suspend fun getRecentPdfs(): List<PdfDocument> {
        return emptyList() // Implement with Room DB if needed
    }
}