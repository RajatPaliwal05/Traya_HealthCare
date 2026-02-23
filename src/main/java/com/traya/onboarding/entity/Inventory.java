package com.traya.onboarding.entity;

import com.traya.onboarding.enums.InventoryStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "inventory")
public class Inventory {
    @Id
    private Long id;
    private String itemName;
    private String itemDescription;
    private int quantity;
    private String location;
    private Long productId;
    private String category;
    private String brand;
    private Integer quantityAvailable = 0;
    private Integer quantityOnOrder = 0;

    @Enumerated(EnumType.STRING)
    private InventoryStatus status = InventoryStatus.IN_STOCK;

    private String warehouseLocation;
    private BigDecimal sellingPrice;
    private String dimensions;
}
