package com.example.demo.Service;

import com.example.demo.Entity.User;
import com.example.demo.Vo.Response;
import com.example.demo.Vo.UserVo;

import javax.servlet.http.HttpSession;

public interface UserService {

    public User selectUserByUserEmail(String email);

    public User selectUserByUserID(String uid);

    public Response checkUserVar(UserVo userVo);

    public void changeNameByUserID(String uid, String name);

    public boolean registerNewUser(UserVo userVo, HttpSession session);

    public void changePasswordByUserID(String uid, String password);


    public boolean findPasswordByUserEmail(String email, String verificationCode, String password, HttpSession session);

}
