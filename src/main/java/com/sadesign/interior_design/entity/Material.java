package com.sadesign.interior_design.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "materials")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Material extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Material name is required")
    @Column(nullable = false)
    private String name;

    @Column
    private String category;

    @Column
    private String supplier;

    @Positive(message = "Cost must be a positive number")
    @Column
    private BigDecimal cost;

    @Column
    private String unit;

    @Positive(message = "Quantity must be a positive number")
    @Column
    private Integer quantity;

    @Column
    private String notes;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;
}