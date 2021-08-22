package com.example.demo.Service.Impl;

import com.example.demo.Dao.QuestionnaireDao;
import com.example.demo.Entity.Questionnaire;
import com.example.demo.Entity.User;
import com.example.demo.Service.QuestionnaireService;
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

    @Override
    public Questionnaire selectQuestionnaireByQuestionnaireID(int qid) {
        return questionnaireDao.selectQuestionnaireByQuestionnaireID(qid);
    }

    @Override
    public boolean updateQuestionnaireTitle(int qid, String title) {
        questionnaireDao.updateQuestionnaireTitle(qid,title);
        return true;
    }

    @Override
    public boolean updateQuestionnaireDescription(int qid, String description) {
        questionnaireDao.updateQuestionnaireDescription(qid,description);
        return true;
    }

}
