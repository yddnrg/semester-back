package com.example.demo.Service.Impl;

import com.example.demo.Dao.QuestionnaireDao;
import com.example.demo.Entity.Questionnaire;
import com.example.demo.Service.QuestionnaireService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class QuestionnaireServiceImpl implements QuestionnaireService {
    @Autowired
    private QuestionnaireDao questionnaireDao;


    @Override
    public void createQuestionnaire(Questionnaire questionnaire) {
        questionnaireDao.createQuestionnaire(questionnaire);
    }
}
