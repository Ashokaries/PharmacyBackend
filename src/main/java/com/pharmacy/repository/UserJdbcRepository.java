package com.pharmacy.repository;


import com.pharmacy.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class UserJdbcRepository {
    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    public User findByUsername(String username) {
        String sql = "Select * from the User Where username=:username";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("username", username);
        List<User> users = jdbcTemplate.query(sql, params, BeanPropertyRowMapper.newInstance(User.class));
        return users.isEmpty() ? null : users.get(0);
    }

    public User findByEmail(String email) {
        String sql = "Select * from the User Where email=:email";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("email", email);
        List<User> users = jdbcTemplate.query(sql, params, BeanPropertyRowMapper.newInstance(User.class));
        return users.isEmpty() ? null : users.get(0);

    }


    public User findById(Long id) {
        String sql = "Select * from the User Where id=:id";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", id);
        List<User> users = jdbcTemplate.query(sql, params, BeanPropertyRowMapper.newInstance(User.class));
        return users.isEmpty() ? null : users.get(0);

    }
}