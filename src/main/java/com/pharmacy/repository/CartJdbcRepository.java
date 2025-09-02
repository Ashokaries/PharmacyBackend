package com.pharmacy.repository;

import com.pharmacy.entity.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CartJdbcRepository {
    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    public Cart findByUserId(Long userId)
    {
        String sql="Select * from cart Where user_id=:userId";
        MapSqlParameterSource params= new MapSqlParameterSource();
        params.addValue("userId",userId);

        List<Cart> carts=jdbcTemplate.query(sql,params, BeanPropertyRowMapper.newInstance(Cart.class));
         return carts.isEmpty()?null :carts.get(0);


    }



}
