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
    public ArrayList<Questionnaire> selectQuestionnaireByKeyWord(String keyword, String userID) {
        return questionnaireDao.selectQuestionnaireByKeyWord(keyword, userID);
    }

    @Override
    public ArrayList<Questionnaire> sortQuestionnaireByRecycled(String userID) {
        return questionnaireDao.sortQuestionnaireByRecycled(userID);
    }

    @Override
    public boolean copyQuestionnaire(int qid, String uid) {
        Questionnaire oldQuestionnaire;
        oldQuestionnaire = questionnaireDao.selectQuestionnaireByQuestionnaireID(qid);
        if (oldQuestionnaire == null) {
            return false;
        }
        Questionnaire questionnaire = new Questionnaire();
        questionnaire.setQuestionnaireType(oldQuestionnaire.getQuestionnaireType());
        questionnaire.setTitle(oldQuestionnaire.getTitle());
        questionnaire.setUserName(uid);
        questionnaire.setStatus(0);
        questionnaire.setOnlyOnce(oldQuestionnaire.isOnlyOnce());
        questionnaire.setDescription(oldQuestionnaire.getDescription());
        questionnaire.setCreationTime(new Date());
        questionnaire.setShowed(true);

        questionnaireDao.createQuestionnaire(questionnaire);
        for (int i = 0; i < 100; i++) ;

        System.out.println(getNowQuestionnaireId(uid));
        questionService.copyQuestionnaireItem(qid, getNowQuestionnaireId(uid));
        return true;
    }

    @Override
    public ArrayList<Questionnaire> selectQuestionnaireByUserName(String userName) {
        return questionnaireDao.selectQuestionnaireByUserName(userName);
    }

    @Override
    public ArrayList<Questionnaire> sortQuestionnaireByCreationTime(String userID) {
        return questionnaireDao.sortQuestionnaireByCreationTime(userID);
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

    @Override
    public boolean emptyBin(String userID, boolean isShowed) {
        questionnaireDao.emptyBin(userID, isShowed);
        return true;
    }

    @Override
    public boolean updateQuestionnaireStatus(int qid, int status) {
        questionnaireDao.updateQuestionnaireStatus(qid, status);
        return true;
    }

    @Override
    public boolean updateQuestionnaireOnlyOnce(int qid, boolean onlyOnce) {
        questionnaireDao.updateQuestionnaireOnlyOnce(qid, onlyOnce);
        return true;
    }

    @Override
    public boolean updateQuestionnaireCreationTime(int qid, Date creationTime) {
        questionnaireDao.updateQuestionnaireCreationTime(qid, creationTime);
        return true;
    }

    @Override
    public boolean updateQuestionnaireShowNum(int qid, boolean showNum) {
        questionnaireDao.updateQuestionnaireShowNum(qid,showNum);
        return true;
    }
}
