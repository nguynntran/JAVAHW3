package org.example;

abstract class Document {
    protected String id;
    protected String documentType;
    
    public String getId() { return id; }

    public String getDocumentType() { return documentType; }
}

class Contract extends Document {
    private final int cost;
    private final String date;

    public Contract(String id, int cost,String date) {
        this.documentType = "CONTRACT";
        this.id = id;
        this.cost = cost;
        this.date = date;
    }

    public int getCost() { return cost; }
    
    public String getDate() { return date; }
}

class Receipt extends Document {
    private final int moneyAmount;

    public Receipt(String id, int moneyAmount) {
        this.documentType = "RECEIPT";
        this.id = id;
        this.moneyAmount = moneyAmount;
    }

    public int getMoneyAmount() { return moneyAmount; }
}

class Resume extends Document {
    private final String name;

    public Resume(String id, String name) {
        this.documentType = "RESUME";
        this.id = id;
        this.name = name;
    }

    public String getName() { return name; }
}