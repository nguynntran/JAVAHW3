package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class LibraryTest {

    @Test
    void testAddDocument() {
        Library<Contract> library = new Library<>();
        Contract contract = new Contract("A1", 100, "19-11-2024");
        library.addDocument(contract);
        assertEquals(contract, library.getDocument("A1"));
    }

    @Test
    void testGetDocumentNotFound() {
        Library<Contract> library = new Library<>();
        assertThrows(IllegalArgumentException.class, () -> {
            library.getDocument("A1");
        });
    }

    @Test
    void testRemoveDocument() {
        Library<Contract> library = new Library<>();
        Contract contract = new Contract("A1", 100, "1-1-2023");
        library.addDocument(contract);
        library.removeDocument("A1");
        assertThrows(IllegalArgumentException.class, () -> {
            library.getDocument("A1");
        });
    }

    @Test
    void testAddDuplicateDocument() {
        Library<Contract> library = new Library<>();
        Contract contract = new Contract("A1", 100, "1-1-2023");
        library.addDocument(contract);
        assertThrows(IllegalArgumentException.class, () -> {
            library.addDocument(contract);
        });
    }
}