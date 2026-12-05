package com.pillmate;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Medication {

    private String name;
    private String dosage;
    private String form;
    private String description;
    private String imagePath;

    private int stockQuantity;
    private int minQuantity;

    private Long id;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public Medication(String name, String dosage, String form, String description, String imagePath, int stockQuantity, int minQuantity) {
        this.name = name;
        this.dosage = dosage;
        this.form = form;
        this.description = description;
        this.imagePath = imagePath;
        this.stockQuantity = stockQuantity;
        this.minQuantity = minQuantity;
    }

    // default constructor needed by Jackson for JSON → object
    public Medication() { }


    public String getName() { return name; }
    public String getDosage() { return dosage; }
    public String getForm() { return form; }
    public String getDescription() { return description; }
    public String getImagePath() { return imagePath; }

    public int getStockQuantity() { return stockQuantity; }
    public int getMinQuantity() { return minQuantity; }

    public void setName(String name) { this.name = name; }
    public void setDosage(String dosage) { this.dosage = dosage; }
    public void setForm(String form) { this.form = form; }
    public void setDescription(String description) { this.description = description; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    @JsonProperty("stockQty")
    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    @JsonProperty("minQty")
    public void setMinQuantity(int minQuantity) {
        this.minQuantity = minQuantity;
    }

    @Override
    public String toString() {
        return name + " - " + dosage + " (" + form + ")";
    }
}
