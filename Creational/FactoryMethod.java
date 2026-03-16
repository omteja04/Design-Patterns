package Creational;

interface Document {

    default void open() {
        System.out.println("Opening " + getName());
    }

    default void save() {
        System.out.println("Saving " + getName());
    }

    default void close() {
        System.out.println("Closing " + getName());
    }

    String getName();
}

class WordDocument implements Document {
    @Override
    public String getName() {
        return "Word Document (.docx)";
    }
}

class PdfDocument implements Document {
    @Override
    public String getName() {
        return "PDF Document (.pdf)";
    }
}

class TextDocument implements Document {
    @Override
    public String getName() {
        return "Text Document (.txt)";
    }
}

abstract class DocumentEditor {
    protected DocumentEditor() {
    }

    public Document editDocument() {
        Document doc = createDocument();

        doc.open();
        doc.save();
        doc.close();

        return doc;
    }

    // Factory Method
    protected abstract Document createDocument();
}

class WordDocumentEditor extends DocumentEditor {
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}

class PdfDocumentEditor extends DocumentEditor {
    @Override
    protected Document createDocument() {
        return new PdfDocument();
    }
}

class TextDocumentEditor extends DocumentEditor {
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}

class FactoryMethodMain {
    public static void main(String[] args) {

        DocumentEditor editor;

        editor = new WordDocumentEditor();
        editor.editDocument();

        System.out.println();

        editor = new PdfDocumentEditor();
        editor.editDocument();

        System.out.println();

        editor = new TextDocumentEditor();
        editor.editDocument();
    }
}
