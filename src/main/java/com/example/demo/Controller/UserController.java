package com.example.demo.Controller;

import com.example.demo.Entity.User;
import com.example.demo.Service.EmailService;
import com.example.demo.Service.UserService;
import com.example.demo.Util.UserUtil;
import com.example.demo.Vo.Response;
import com.example.demo.Vo.UserVo;
import org.apache.catalina.session.StandardSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;


@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private EmailService emailService;

    @PostMapping("/api/register")
    public Response newUserRegister(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        String uid = reMap.get("uid");
        String password = reMap.get("password");
        String rePassword = reMap.get("re_password");
        String email = reMap.get("email");
        String verificationCode = reMap.get("verificationCode");
        try {
            User repeatNameUser = userService.selectUserByUserID(uid);
            User repeatEmailUser = userService.selectUserByUserEmail(email);
            UserVo userVo = new UserVo(uid, password, email, verificationCode);
            System.out.println(userVo.getEmail());
            response = userService.checkUserVar(userVo);
            if (response == null) {
                if (repeatNameUser != null) {
                    response = Response.createByErrorMessage("用户名已存在");
                } else if (repeatEmailUser != null) {
                    response = Response.createByErrorMessage("用户邮箱已存在");
                } else if (!password.equals(rePassword)) {
                    response = Response.createByErrorMessage("两次密码输入不一致，请重新输入");
                } else {
                    if (userService.registerNewUser(userVo, request.getSession())) {
                        response = Response.createBySuccessMessage("用户注册成功！");
                    } else {
                        response = Response.createByErrorMessage("验证码错误");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/login")
    public Response userLogin(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        String key = reMap.get("key");
        String password = reMap.get("password");
        try {
            User user;

            if (UserUtil.checkUserID(key)) {
                user = userService.selectUserByUserID(key);
            } else if (UserUtil.checkUserEmail(key)) {
                user = userService.selectUserByUserEmail(key);
            } else {
                return Response.createByErrorMessage("请输入正确格式的邮箱或用户名");
            }
            if (user != null) {
                if (user.getUserPassword().equals(password)) {
                    HttpSession session = request.getSession();
                    if (session.getAttribute("uid") != null && session.getAttribute("uid").toString().equals(user.getUserID())) {
                        response = Response.createBySuccessMessage("用户已登录！");
                    } else {
                        session.setAttribute("uid", user.getUserID());
                        response = Response.createBySuccessMessage("登录成功");
                        if(session.getAttribute("uid")==null)
                            System.out.println("1");
                    }
                } else {
                    response = Response.createByErrorMessage("密码错误");
                }
            } else {
                response = Response.createByErrorMessage("用户不存在，请先注册");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @GetMapping("api/logout")
    public Response logout(HttpServletRequest request) {
        Response response = null;
        try {
            HttpSession session = request.getSession();
            session.removeAttribute("uid");
            response = Response.createBySuccessMessage("注销登录成功");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/send_email")
    public Response sendEmail(@RequestBody Map<String, String> reMap, HttpServletRequest request) {
        Response response;
        String email = reMap.get("email");
        try {
            emailService.sendMimeMail(email, request.getSession());
            response = Response.createBySuccessMessage("验证码发送成功");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @GetMapping("/api/my_info")
    public Response userInfo(HttpServletRequest request) {
        Response response = null;
        Map<String, User> map = new HashMap<String, User>();
        try {
            String uid = (String) request.getSession().getAttribute("uid");
            User user = userService.selectUserByUserID(uid);
            map.put("user", user);
            response = Response.createBySuccess("成功获取用户信息", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/change_name")
    public Response changeUserInfo(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        String name = reMap.get("name");

        try {
            String uid = (String) request.getSession().getAttribute("uid");
            System.out.println(uid);
            userService.changeNameByUserID(uid, name);
            response = Response.createBySuccessMessage("修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }


    @PostMapping("/api/change_password")
    public Response changePassword(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        String oldPassword = reMap.get("old_password");
        String newPassword = reMap.get("new_password");
        String reNewPassword = reMap.get("re_new_password");

        try {
            String uid = (String) request.getSession().getAttribute("uid");
            User user = userService.selectUserByUserID(uid);
            String trueOldPassword = user.getUserPassword();
            if (oldPassword.equals("") || newPassword.equals("") || reNewPassword.equals("")) {
                response = Response.createByErrorMessage("以上信息均不能为空");
            } else {
                if (!oldPassword.equals(trueOldPassword)) {
                    response = Response.createByErrorMessage("旧密码输入错误，请重新输入");
                } else if (!reNewPassword.equals(newPassword)) {
                    response = Response.createByErrorMessage("新密码两次输入不一致，请重新输入");
                } else if (!UserUtil.checkUserPassword(newPassword)) {
                    response = Response.createByErrorMessage("新密码格式错误，密码必须包含大小写字母和数字的组合，可以使用特殊字符，长度在8-20之间");
                } else {
                    userService.changePasswordByUserID(user.getUserID(), newPassword);
                    response = Response.createBySuccessMessage("修改密码成功");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/find_change_password")
    public Response findChangeUserPassword(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        String password = reMap.get("password");
        String re_password = reMap.get("re_password");
        String email = reMap.get("email");
        String verificationCode = reMap.get("verificationCode");

        try {
            User user;
            if (UserUtil.checkUserEmail(email)) {
                user = userService.selectUserByUserEmail(email);
                if (user == null) {
                    response = Response.createByErrorMessage("该邮箱未被注册");
                } else if (!UserUtil.checkUserPassword(password)) {
                    response = Response.createByErrorMessage("新密码格式错误，密码必须包含大小写字母和数字的组合，可以使用特殊字符，长度在8-20之间");
                } else if (!re_password.equals(password)) {
                    response = Response.createByErrorMessage("新密码两次输入不一致，请重新输入");
                }else {
                    if (userService.findPasswordByUserEmail(email, verificationCode, password, request.getSession())) {
                        response = Response.createBySuccessMessage("重置密码成功");
                    } else {
                        response = Response.createByErrorMessage("验证码错误");
                    }
                }
            } else {
                return Response.createByErrorMessage("请输入正确格式的邮箱或用户名");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }
}
