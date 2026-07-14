# PDF Modifier - Android App

A lightweight Android application for PDF modification, supporting viewing, editing, annotations, merging, splitting, and more.

## Features

- 📄 **View PDFs** - Display PDF documents with zoom and navigation
- ✏️ **Annotate** - Add notes, highlights, and drawings
- 🔀 **Merge PDFs** - Combine multiple PDF files
- ✂️ **Split PDFs** - Extract pages from documents
- 🔄 **Rotate Pages** - Rotate pages clockwise/counterclockwise
- 📝 **Add Text** - Insert text on PDF pages
- 🎨 **Customize** - Change colors, fonts, and styling
- 💾 **Export** - Save modified PDFs

## Tech Stack

- **Language**: Kotlin
- **Framework**: Android (API 21+)
- **PDF Library**: Apache PDFBox
- **Architecture**: MVVM + Repository Pattern
- **UI**: Material Design 3
- **Database**: Room (for recent files)
- **Async**: Coroutines

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/pdfmodifier/
│   │   ├── ui/
│   │   │   ├── MainActivity.kt
│   │   │   ├── PdfViewerActivity.kt
│   │   │   └── PdfEditorActivity.kt
│   │   ├── viewmodel/
│   │   │   └── PdfViewModel.kt
│   │   ├── repository/
│   │   │   └── PdfRepository.kt
│   │   ├── services/
│   │   │   └── PdfService.kt
│   │   └── models/
│   │       └── PdfDocument.kt
│   └── res/
│       ├── layout/
│       ├── values/
│       └── drawable/
├── build.gradle.kts
└── AndroidManifest.xml
```

## Setup

1. Open in Android Studio
2. Sync Gradle files
3. Run on emulator or device (API 21+)

## Usage

- Launch app → Select PDF → View/Edit → Save modified PDF

## Permissions

- `READ_EXTERNAL_STORAGE` - Read PDF files
- `WRITE_EXTERNAL_STORAGE` - Save modified PDFs
- `MANAGE_EXTERNAL_STORAGE` - Access all files

## License

MIT License