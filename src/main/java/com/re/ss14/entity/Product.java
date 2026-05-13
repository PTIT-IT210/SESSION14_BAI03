package com.re.ss14.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Version;import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
public class Product {
    @Id
    private Long id;
    private String productName;
    private int quantity;
    private double price;
    private int stock;

    @Version
    private int version;
}
