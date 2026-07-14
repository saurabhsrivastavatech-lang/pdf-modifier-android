package com.example.pdfmodifier.models

import java.io.Serializable

data class PdfDocument(
    val id: String,
    val name: String,
    val path: String,
    val pageCount: Int,
    val fileSize: Long,
    val lastModified: Long,
    val isModified: Boolean = false
) : Serializable

data class PdfPage(
    val pageIndex: Int,
    val width: Float,
    val height: Float,
    val rotation: Int = 0,
    val imageData: ByteArray? = null,
    val annotations: List<PdfAnnotation> = emptyList()
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as PdfPage

        if (pageIndex != other.pageIndex) return false
        if (width != other.width) return false
        if (height != other.height) return false
        if (rotation != other.rotation) return false
        if (imageData != null) {
            if (other.imageData == null) return false
            if (!imageData.contentEquals(other.imageData)) return false
        } else if (other.imageData != null) return false
        if (annotations != other.annotations) return false

        return true
    }

    override fun hashCode(): Int {
        var result = pageIndex
        result = 31 * result + width.hashCode()
        result = 31 * result + height.hashCode()
        result = 31 * result + rotation
        result = 31 * result + (imageData?.contentHashCode() ?: 0)
        result = 31 * result + annotations.hashCode()
        return result
    }
}

data class PdfAnnotation(
    val type: AnnotationType,
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val content: String? = null,
    val color: Int = 0xFFFFFF
) : Serializable

enum class AnnotationType {
    HIGHLIGHT,
    UNDERLINE,
    STRIKETHROUGH,
    NOTE,
    DRAWING,
    TEXT_BOX
}