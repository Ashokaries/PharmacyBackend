package com.pharmacy.service;

import com.pharmacy.entity.Cart;
import com.pharmacy.entity.CartItem;
import com.pharmacy.entity.User;
import com.pharmacy.repository.CartItemJdbcRepository;
import com.pharmacy.repository.CartJdbcRepository;
import com.pharmacy.repository.ProductJdbcRepository;
import com.pharmacy.repository.UserJdbcRepository;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
@AllArgsConstructor
public class CartService {
    private  final CartJdbcRepository cartJdbcRepository;
    private final ProductJdbcRepository productJdbcRepository;
    private final UserJdbcRepository userJdbcRepository;
    private final CartItemJdbcRepository cartItemJdbcRepository;

    @Transactional(readOnly=true)
    public Page<CartItem> listCartItems(Long userId, Pageable pageable)
    {
        //Find User  validate user Exists

        User user= userJdbcRepository.findById(userId);
         if (user==null)
         {
             throw new IllegalArgumentException("User NOT Found");
         }

         Cart cart=cartJdbcRepository.findByUserId(userId);
          if (cart==null)
          {
              throw  new IllegalArgumentException("Cart not found");

          }
          //pagination params
          int offset=(int) pageable.getOffset();
          int limit=pageable.getPageSize();

        List<CartItem>  items = cartItemJdbcRepository.findAllByCartId(cart.getId(), limit,offset);
        int total=cartItemJdbcRepository.getCountByCartId(cart.getId());
         return new PageImpl<>(items,pageable,total);




    }

}
