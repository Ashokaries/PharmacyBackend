package com.pharmacy.service;

import com.pharmacy.entity.Product;
import com.pharmacy.repository.CartItemJdbcRepository;
import com.pharmacy.repository.CartJdbcRepository;
import com.pharmacy.repository.ProductJdbcRepository;

import com.pharmacy.repository.UserJdbcRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    private final CartItemJdbcRepository cartItemJdbcRepository;
    private final CartJdbcRepository cartJdbcRepository;
    private final ProductJdbcRepository productJdbcRepository;
    private final UserJdbcRepository userJdbcRepository;

@Transactional(readOnly = true)
    public Page<Product> listProducts(String name, Pageable pageable)
    {
        int offset=(int)pageable.getOffset();
        int limit= pageable.getPageSize();

        List<Product> products=productJdbcRepository.findAllByName(name,offset,limit);

         int total=productJdbcRepository.getCountByName(name);

         return new PageImpl<>(products,pageable,total);

    }

}
