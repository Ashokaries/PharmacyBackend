package com.pharmacy.dto;

import lombok.Data;

@Data
public class ProductDTO {
private long id;
private String name;
private String description;
private Double price;
private Integer stock;
}
