package com.example.demo.Service;

import com.example.demo.Entity.Key;

public interface KeyService {

    public String selectKeyByQuestionnaireID(int qid);

    public boolean updateSecretKey(int qid, String secretKey);

    public void createKey(Key key);

    public int selectQuestionnaireIDByKey(String secretKey);

    public String checkKey(String secretKey);
}
