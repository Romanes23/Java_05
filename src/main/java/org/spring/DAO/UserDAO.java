package org.spring.DAO;

import org.spring.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class UserDAO {
    @Autowired
private JdbcTemplate jdbcTemplate;
public int saveUser(User user){
    String sql = "insert into user (name,email,password) values (?,?,?)";
    int i = jdbcTemplate.update(sql, user.getFullName(),user.getEmail(), user.getPassword());
    return i;
}



}
