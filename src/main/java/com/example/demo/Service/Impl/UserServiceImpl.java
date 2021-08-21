package com.example.demo.Service.Impl;

import com.example.demo.Dao.UserDao;
import com.example.demo.Entity.User;
import com.example.demo.Service.EmailService;
import com.example.demo.Service.UserService;
import com.example.demo.Util.UserUtil;
import com.example.demo.Vo.Response;
import com.example.demo.Vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;
    @Autowired
    private EmailService emailService;

    @Override
    public User selectUserByUserEmail(String email) {
        return userDao.selectUserByUserEmail(email);
    }

    @Override
    public User selectUserByUserID(String uid) {
        return userDao.selectUserByUserID(uid);
    }

    @Override
    public boolean registerNewUser(UserVo userVo, HttpSession session) {
        if (emailService.compareVerificationCode(userVo.getVerificationCode(), userVo.getEmail(), session)) {
            User user = UserVo.ToUser(userVo);
            System.out.println(user.getUserName());
            userDao.registerNewUser(user);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void changePasswordByUserID(String uid, String password) {
        userDao.changePasswordByUserID(uid, password);
    }



    @Override
    public boolean findPasswordByUserEmail(String email, String verificationCode, String password, HttpSession session) {
        if (emailService.compareVerificationCode(verificationCode, email, session)) {
            String uid = selectUserByUserEmail(email).getUserID();
            userDao.changePasswordByUserID(uid, password);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Response checkUserVar(UserVo userVo) {
        if (!UserUtil.checkUserID(userVo.getUid())) {
            return Response.createByErrorMessage("格式错误，用户名只能包含字母，数字与下划线，长度在3-16之间");
        } else if (!UserUtil.checkUserPassword(userVo.getPassword())) {
            return Response.createByErrorMessage("格式错误，密码必须包含大小写字母和数字的组合，可以使用特殊字符，长度在8-20之间");
        } else if (!UserUtil.checkUserEmail(userVo.getEmail())) {
            return Response.createByErrorMessage("请输入合法的email地址");
        } else if (!UserUtil.checkUserVerificationCode(userVo.getVerificationCode())) {
            return Response.createByErrorMessage("格式错误，验证码为6位数字");
        } else {
            return null;
        }
    }

    @Override
    public void changeNameByUserID(String uid, String name) {
        userDao.changeNameByUserID(uid, name);
    }


}
