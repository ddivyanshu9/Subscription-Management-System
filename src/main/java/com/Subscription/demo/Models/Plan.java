package com.Subscription.demo.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Data
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // e.g., "Premium 4K"

    @Column(nullable = false)
    private BigDecimal price; // Use BigDecimal for money!

    @Column(nullable = false)
    private int validityInDays; // e.g., 30

    // Relationship: Many Plans belong to One Platform
    @ManyToOne
    @JoinColumn(name = "platform_id")
    @JsonBackReference
    private Platform platform;

    public Plan(Platform platform, int validityInDays, BigDecimal price, String name) {
        this.platform = platform;
        this.validityInDays = validityInDays;
        this.price = price;
        this.name = name;
    }

    public Plan() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Platform getPlatform() {
        return platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public int getValidityInDays() {
        return validityInDays;
    }

    public void setValidityInDays(int validityInDays) {
        this.validityInDays = validityInDays;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}