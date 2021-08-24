package com.example.demo.Service.Impl;

import com.example.demo.Dao.QuestionDao;
import com.example.demo.Dao.QuestionnaireDao;
import com.example.demo.Entity.Questionnaire;
import com.example.demo.Entity.User;
import com.example.demo.Service.QuestionService;
import com.example.demo.Service.QuestionnaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;

@Service
public class QuestionnaireServiceImpl implements QuestionnaireService {
    @Autowired
    private QuestionnaireDao questionnaireDao;
    @Autowired
    private QuestionService questionService;
    @Autowired
    private QuestionDao questionDao;

    @Override
    public void createQuestionnaire(Questionnaire questionnaire) {
        questionnaireDao.createQuestionnaire(questionnaire);

    }

    @Override
    public Integer getNowQuestionnaireId(String uid) {
        return questionnaireDao.getNowQuestionnaireId(uid);
    }


    @Override
    public Questionnaire selectQuestionnaireByQuestionnaireID(int qid) {
        return questionnaireDao.selectQuestionnaireByQuestionnaireID(qid);
    }

    @Override
    public boolean updateQuestionnaireTitle(int qid, String title) {
        questionnaireDao.updateQuestionnaireTitle(qid, title);
        return true;
    }

    @Override
    public boolean updateQuestionnaireDescription(int qid, String description) {
        questionnaireDao.updateQuestionnaireDescription(qid, description);
        return true;
    }

    @Override
    public boolean deleteQuestionnaire(int qid) {
        Questionnaire questionnaire;
        questionnaire = questionnaireDao.selectQuestionnaireByQuestionnaireID(qid);
        if (questionnaire == null) {
            return false;
        }
        questionnaireDao.deleteQuestionnaire(qid);
        return true;
    }

    @Override
    public ArrayList<Questionnaire> selectQuestionnaireByKeyWord(String keyword) {
        return questionnaireDao.selectQuestionnaireByKeyWord(keyword);
    }

    @Override
    public ArrayList<Questionnaire> sortQuestionnaireByRecycled() {
        return questionnaireDao.sortQuestionnaireByRecycled();
    }

    @Override
    public Questionnaire copyQuestionnaire(int qid) {
        Questionnaire questionnaire;
        questionnaire = questionnaireDao.selectQuestionnaireByQuestionnaireID(qid);
        if (questionnaire == null) {
            return null;
        }
        questionnaireDao.copyQuestionnaire(qid);
        Questionnaire newQuestionnaire = new Questionnaire();
        newQuestionnaire.setCreationTime(new Date());
        newQuestionnaire.setDescription(questionnaire.getDescription());
        newQuestionnaire.setQuestionnaireType(questionnaire.getQuestionnaireType());
        newQuestionnaire.setRecycled(0);
        newQuestionnaire.setReleaseTime(questionnaire.getReleaseTime());
        newQuestionnaire.setShowed(true);
        newQuestionnaire.setUserName(questionnaire.getUserName());
        newQuestionnaire.setTitle(questionnaire.getTitle());
        newQuestionnaire.setStatus("0");

        createQuestionnaire(newQuestionnaire);


        for (int i = 0; i < 10000; i++) ;

        questionService.copyQuestionnaireItem(qid, getNowQuestionnaireId(questionnaire.getUserName()));
        return newQuestionnaire;
    }

    @Override
    public ArrayList<Questionnaire> selectQuestionnaireByUserName(String userName) {
        return questionnaireDao.selectQuestionnaireByUserName(userName);
    }

    @Override
    public ArrayList<Questionnaire> sortUserQuestionnaireByCreationTime(String uid) {
        return questionnaireDao.sortUserQuestionnaireByCreationTime(uid);
    }

    @Override
    public boolean deleteQuestionnaireToBin(int qid, boolean isShowed) {
        Questionnaire questionnaire;
        questionnaire = questionnaireDao.selectQuestionnaireByQuestionnaireID(qid);
        if (questionnaire == null) {
            return false;
        }
        questionnaireDao.deleteQuestionnaireToBin(qid, isShowed);
        return true;
    }

}
