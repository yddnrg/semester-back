package com.example.demo.Dao;

import com.example.demo.Entity.Key;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

@Mapper
public interface KeyDao {
    public String selectKeyByQuestionnaireID(int qid);

    public boolean updateSecretKey(int qid, String secretKey);

    public void createKey(Key key);

    public int selectQuestionnaireIDByKey(String secretKey);

    public String checkKey(String secretKey);
}
