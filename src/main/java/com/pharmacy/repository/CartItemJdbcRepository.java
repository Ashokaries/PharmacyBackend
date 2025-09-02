package com.pharmacy.repository;

import com.pharmacy.entity.CartItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CartItemJdbcRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;
    /*
    @param cartId  FOR CART ID
    @param offset pagination offset
    @param limit pagination limit
    @return List of CartItems

    */
    public List<CartItem> findAllByCartId(Long cartId, int offset, int limit)
    {
        String sql="SELECT * FROM cart_item where cart_id= :cartId LIMIT=:limit OFFSET= :offset";
        MapSqlParameterSource params= new MapSqlParameterSource();
        params.addValue("CartID", cartId);
        params.addValue("limit",limit);
        params.addValue("offset",offset);

        return jdbcTemplate.query(sql,params, BeanPropertyRowMapper.newInstance(CartItem.class));

    }
    public int getCountByCartId(Long cartId)
    {
        String sql="Select Count(*) from cart_item where cart_id=:cartId";
       MapSqlParameterSource params =new MapSqlParameterSource();
       params.addValue("CartId",cartId);

       Integer Count=jdbcTemplate.queryForObject(sql,params,Integer.class);
       return Count !=null? Count :0;

    }



}
