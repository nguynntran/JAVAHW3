package org.example;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java -jar DocParser.jar <filename>");
            return;
        }

        String filename = args[0];

        try {
            Document document = DocumentParser.parseDocument(filename);

            System.out.println("Class: " + document.getClass().getSimpleName());
            System.out.println("ID: " + document.getId());
            System.out.println("Document Type: " + document.getDocumentType());

            if (document instanceof Contract) {
                Contract contract = (Contract) document;
                System.out.println("Cost: " + contract.getCost());
                System.out.println("Date: " + contract.getDate());

            } else if (document instanceof Receipt) {
                Receipt receipt = (Receipt) document;
                System.out.println("Money Amount: " + receipt.getMoneyAmount());

            } else if (document instanceof Resume) {
                Resume resume = (Resume) document;
                System.out.println("Name: " + resume.getName());
            }

        } catch (DocumentParseException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}