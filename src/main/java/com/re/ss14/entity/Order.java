package com.re.ss14.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    private Long orderId;
    private Long userId;
    private Long productId;
    private int quantity;
    private double totalAmount;
    private String status;
    private LocalDateTime createdAt;
}
