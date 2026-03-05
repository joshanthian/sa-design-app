package com.sadesign.interior_design.entity;

import jakarta.persistence.*;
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

    @Column(nullable = false)
    private String name;

    @Column
    private String category;

    @Column
    private String supplier;

    @Column
    private BigDecimal cost;

    @Column
    private String unit;

    @Column
    private Integer quantity;

    @Column
    private String notes;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;
}