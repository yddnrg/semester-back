package com.example.demo.Dao;

import com.example.demo.Entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;

@Mapper
public interface UserDao {
    public User selectUserByUserID(String uid);

    public User selectUserByUserEmail(String email);

    public void registerNewUser(User user);

    public void changePasswordByUserID(@Param("uid") String uid, @Param("password") String password);

    public void changeNameByUserID(@Param("uid") String uid, @Param("name") String name);


}
