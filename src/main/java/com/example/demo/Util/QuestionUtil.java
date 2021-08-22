package com.example.demo.Util;

import com.example.demo.Entity.Question;
import com.example.demo.Entity.User;
import com.example.demo.Vo.UserVo;

public class QuestionUtil {
    private static QuestionUtil instance;

    private QuestionUtil() {
    }

    public static QuestionUtil getInstance() {
        if (instance == null) instance = new QuestionUtil();
        return instance;
    }
    public static boolean check(String... arc){
        for(String tem : arc){
            if(tem==null || tem.length()==0) {
                return false;
            }
        }return true;
    }
}
