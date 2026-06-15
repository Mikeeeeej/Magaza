package com.magaza.magaza.model;

import java.time.LocalDate;

public class Review {
    private Long id;
    private Long toyId;
    private String reviewerName;
    private String comment;
    private Integer rating;
    private LocalDate date;

    public Review() {}

    public Review(Long id, Long toyId, String reviewerName, String comment, Integer rating, LocalDate date) {
        this.id = id;
        this.toyId = toyId;
        this.reviewerName = reviewerName;
        this.comment = comment;
        this.rating = rating;
        this.date = date;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getToyId() { return toyId; }
    public void setToyId(Long toyId) { this.toyId = toyId; }
    public String getReviewerName() { return reviewerName; }
    public void setReviewerName(String reviewerName) { this.reviewerName = reviewerName; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
