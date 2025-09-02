package com.pharmacy.repository;

import com.pharmacy.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductJdbcRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    public List<Product> findAllByName(String name, int offset, int limit)
    {
        String sql="Select * from Product Where (:name IS NULL or LOWER(name) LIKE LOWER(CONCAT('%', :name ,'%'))) LIMIT=:limit OFFSET=:offset";
        MapSqlParameterSource params= new MapSqlParameterSource();
        params.addValue("name",name);
        params.addValue("limit",limit);
        params.addValue("offset",offset);

        return jdbcTemplate.query(sql,params, BeanPropertyRowMapper.newInstance(Product.class));

    }

    public int getCountByName(String name)
    {
        String sql="Select * from Product Where (:name IS NULL or LOWER(name) LIKE LOWER(CONCAT('%', :name,'%')))";
        MapSqlParameterSource params= new MapSqlParameterSource();
        params.addValue("name",name);
         Integer count=jdbcTemplate.queryForObject(sql,params, Integer.class);
          return count!=null?count:0;


    }

}
