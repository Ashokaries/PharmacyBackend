package com.pharmacy.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

    /*Products id */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //product name

   @Column(nullable=false)
    private String name;

    //product description

   @Column(nullable=false)
    private String description;

   //Product price
   @Column(nullable=false)
    private Double price;

   //product available stock
    @Column(nullable=false)
    private  Integer stock;

}
