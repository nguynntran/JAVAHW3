package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DocumentParserTest {
    @Test
    void testParseDocument() throws DocumentParseException {
        Document document = DocumentParser.parseDocument("src/test/resources/contract.json");
        assertTrue(document instanceof Document);
    }

    @Test
    void testParseContract() throws DocumentParseException {
        Document document = DocumentParser.parseDocument("src/test/resources/contract.json");
        assertTrue(document instanceof Contract);
    }

    @Test
    void testParseReceipt() throws DocumentParseException {
        Document document = DocumentParser.parseDocument("src/test/resources/receipt.json");
        assertTrue(document instanceof Receipt);
    }

    @Test
    void testParseResume() throws DocumentParseException {
        Document document = DocumentParser.parseDocument("src/test/resources/resume.json");
        assertTrue(document instanceof Resume);
    }

    @Test
    void testFileNotFound() {
        assertThrows(DocumentParseException.class, () -> { DocumentParser.parseDocument("src/test/resources/fileNotFound.json");}, "File not found");
    }

    @Test
        // test for file is missing type of document
    void testInvalidFile1() {
        assertThrows(DocumentParseException.class, () -> { DocumentParser.parseDocument("src/test/resources/missingfield.json");}, "Missing Field");
    }
    @Test
        // test for unsupported file
    void testInvalidFile2() {
        assertThrows(DocumentParseException.class, () -> { DocumentParser.parseDocument("src/test/resources/unsupported.json");}, "Unsupported File");
    }
}