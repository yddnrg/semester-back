package com.example.demo.Vo;

import com.example.demo.Entity.User;
import lombok.Data;
import net.minidev.json.annotate.JsonIgnore;

@Data
public class UserVo {
    private String uid;
    private String name;
    private String password;
    private String email;
    private boolean isAdmin;
    private boolean available;
    private boolean isVIP;


    @JsonIgnore
    private String verificationCode = null;
    @JsonIgnore
    private static int totUserNum = 0;

    @JsonIgnore
    public UserVo(String uid, String password, String email, String verificationCode) {
        this.uid = uid;
        this.password = password;
        this.email = email;
        this.verificationCode = verificationCode;
    }

    @JsonIgnore
    public static User ToUser(UserVo userVo) {
        User user = new User();
        user.setUserID(userVo.uid);
        user.setEmail(userVo.email);
        user.setUserPassword(userVo.password);
        user.setUserName("用户" + String.format("%09d", (int) (Math.random() * 100000000)));
        return user;
    }

}
