package com.example.pdfmodifier.viewmodel

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdfmodifier.models.PdfDocument
import com.example.pdfmodifier.models.PdfPage
import com.example.pdfmodifier.repository.PdfRepository
import kotlinx.coroutines.launch

class PdfViewModel : ViewModel() {

    private val repository = PdfRepository()

    private val _recentPdfs = MutableLiveData<List<PdfDocument>>()
    val recentPdfs: LiveData<List<PdfDocument>> = _recentPdfs

    private val _currentPdfPages = MutableLiveData<List<PdfPage>>()
    val currentPdfPages: LiveData<List<PdfPage>> = _currentPdfPages

    private val _loadingState = MutableLiveData<Boolean>()
    val loadingState: LiveData<Boolean> = _loadingState

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun loadPdf(uri: Uri) {
        viewModelScope.launch {
            _loadingState.postValue(true)
            try {
                val pages = repository.loadPdfPages(uri)
                _currentPdfPages.postValue(pages)
            } catch (e: Exception) {
                _errorMessage.postValue(e.message ?: "Error loading PDF")
            } finally {
                _loadingState.postValue(false)
            }
        }
    }

    fun mergePdfs(uris: List<Uri>) {
        viewModelScope.launch {
            _loadingState.postValue(true)
            try {
                repository.mergePdfs(uris)
                _errorMessage.postValue("PDFs merged successfully")
            } catch (e: Exception) {
                _errorMessage.postValue("Error merging PDFs: ${e.message}")
            } finally {
                _loadingState.postValue(false)
            }
        }
    }

    fun rotatePage(pageIndex: Int, rotation: Int) {
        viewModelScope.launch {
            try {
                repository.rotatePage(pageIndex, rotation)
            } catch (e: Exception) {
                _errorMessage.postValue("Error rotating page: ${e.message}")
            }
        }
    }

    fun addTextToPdf(text: String) {
        viewModelScope.launch {
            try {
                repository.addTextToPdf(text)
            } catch (e: Exception) {
                _errorMessage.postValue("Error adding text: ${e.message}")
            }
        }
    }

    fun deletePageFromPdf(pageIndex: Int) {
        viewModelScope.launch {
            try {
                repository.deletePageFromPdf(pageIndex)
            } catch (e: Exception) {
                _errorMessage.postValue("Error deleting page: ${e.message}")
            }
        }
    }

    fun extractPages(ranges: String) {
        viewModelScope.launch {
            try {
                repository.extractPages(ranges)
            } catch (e: Exception) {
                _errorMessage.postValue("Error extracting pages: ${e.message}")
            }
        }
    }

    fun exportPdf() {
        viewModelScope.launch {
            try {
                repository.exportPdf()
            } catch (e: Exception) {
                _errorMessage.postValue("Error exporting PDF: ${e.message}")
            }
        }
    }

    fun saveEditedPdf() {
        viewModelScope.launch {
            _loadingState.postValue(true)
            try {
                repository.saveEditedPdf()
                _errorMessage.postValue("PDF saved successfully")
            } catch (e: Exception) {
                _errorMessage.postValue("Error saving PDF: ${e.message}")
            } finally {
                _loadingState.postValue(false)
            }
        }
    }

    fun loadRecentPdfs() {
        viewModelScope.launch {
            try {
                val recent = repository.getRecentPdfs()
                _recentPdfs.postValue(recent)
            } catch (e: Exception) {
                _errorMessage.postValue("Error loading recent PDFs: ${e.message}")
            }
        }
    }
}