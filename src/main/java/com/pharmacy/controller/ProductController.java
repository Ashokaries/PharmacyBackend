package com.pharmacy.controller;

import com.pharmacy.dto.ProductDTO;
import com.pharmacy.entity.Product;
import com.pharmacy.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public Page<ProductDTO> listProducts(@RequestParam(required = false)String name,
                                         @RequestParam(defaultValue="0")int page,
                                         @RequestParam(defaultValue ="10") int size)
    {
        Pageable pageable= PageRequest.of(page,size);

        Page<Product> products= productService.listProducts(name,pageable);

        return products.map(this::toDTO);


    }
    private ProductDTO toDTO(Product product)
    {
     ProductDTO dto=new ProductDTO();
        BeanUtils.copyProperties(product,dto);
        return dto;
           }

}
