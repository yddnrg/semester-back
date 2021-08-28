package com.example.demo.Service.Impl;

import com.example.demo.Dao.KeyDao;
import com.example.demo.Entity.Key;
import com.example.demo.Service.KeyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class KeyServiceImpl implements KeyService {
    @Autowired
    private KeyDao keyDao;

    @Override
    public String selectKeyByQuestionnaireID(int qid) {
        return keyDao.selectKeyByQuestionnaireID(qid);
    }

    @Override
    public boolean updateSecretKey(int qid, String secretKey) {
        keyDao.updateSecretKey(qid,secretKey);
        return true;
    }

    @Override
    public void createKey(Key key) {
        keyDao.createKey(key);
    }

    @Override
    public int selectQuestionnaireIDByKey(String secretKey) {
        System.out.println("secretKey");
        System.out.println(secretKey);
        return keyDao.selectQuestionnaireIDByKey(secretKey);
    }

    @Override
    public String checkKey(String secretKey) {
        return keyDao.checkKey(secretKey);
    }
}
