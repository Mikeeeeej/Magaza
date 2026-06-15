package com.magaza.magaza.model;

public class Toy {
    private Long id;
    private String name;
    private String description;
    private Long categoryId;
    private Long manufacturerId;
    private Double price;
    private Integer stockQuantity;
    private String ageRange;
    private String imageUrl;

    public Toy() {}

    public Toy(Long id, String name, String description, Long categoryId, Long manufacturerId, Double price, Integer stockQuantity, String ageRange, String imageUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.categoryId = categoryId;
        this.manufacturerId = manufacturerId;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.ageRange = ageRange;
        this.imageUrl = imageUrl;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public Long getManufacturerId() { return manufacturerId; }
    public void setManufacturerId(Long manufacturerId) { this.manufacturerId = manufacturerId; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
    public String getAgeRange() { return ageRange; }
    public void setAgeRange(String ageRange) { this.ageRange = ageRange; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
