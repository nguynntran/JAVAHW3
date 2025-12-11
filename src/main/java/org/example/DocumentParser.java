package org.example;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class DocumentParser {

    public static Document parseDocument(String fileName) throws DocumentParseException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            StringBuilder jsonBuilder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonBuilder.append(line);
            }
            String json = jsonBuilder.toString();
            return parseJson(json);
        } catch (IOException e) {
            throw new DocumentParseException("File not found: " + fileName, DocumentParseException.ErrorType.FILE_NOT_FOUND);
        }
    }

    private static Document parseJson(String json) throws DocumentParseException {
        String id = extractField(json, "id");
        String documentType = extractField(json, "document_type");

        try {
            switch (documentType) {
                case "CONTRACT":
                    int cost = Integer.parseInt(extractField(json, "cost"));
                    String date = extractField(json, "date");
                    return new Contract(id, cost, date);

                case "RECEIPT":
                    int moneyAmount = Integer.parseInt(extractField(json, "money_amount"));
                    return new Receipt(id, moneyAmount);

                case "RESUME":
                    String name = extractField(json, "name");
                    return new Resume(id, name);

                default:
                    throw new DocumentParseException("Unsupported document type: " + documentType, DocumentParseException.ErrorType.UNSUPPORTED_VALUE_TYPE);
            }
        } catch (NumberFormatException e) {
            throw new DocumentParseException("Invalid number format in the document", DocumentParseException.ErrorType.UNSUPPORTED_VALUE_TYPE);
        }
    }

    private static String extractField(String json, String field) throws DocumentParseException {
        String regex = "\"" + field + "\"\\s*:\\s*(\"([^\"]*)\"|(\\d+))";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
        java.util.regex.Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return matcher.group(2) != null ? matcher.group(2) : matcher.group(3);
        } else {
            throw new DocumentParseException("Missing field: " + field, DocumentParseException.ErrorType.MISSING_FIELD);
        }
    }
}
