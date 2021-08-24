package com.example.demo.Service;

import com.example.demo.Entity.Questionnaire;
import com.example.demo.Entity.User;

import java.util.ArrayList;

public interface QuestionnaireService {

     public void createQuestionnaire(Questionnaire questionnaire);

     public Integer getNowQuestionnaireId(String uid);

     public Questionnaire selectQuestionnaireByQuestionnaireID(int qid);

     public boolean updateQuestionnaireTitle(int qid, String title);

     public boolean updateQuestionnaireDescription(int qid, String description);

     public boolean deleteQuestionnaire(int qid);

     public ArrayList<Questionnaire> selectQuestionnaireByKeyWord(String keyword);

     public ArrayList<Questionnaire> sortQuestionnaireByRecycled();

     public Questionnaire copyQuestionnaire(int qid);

     public ArrayList<Questionnaire> selectQuestionnaireByUserName(String userName);

     public ArrayList<Questionnaire> sortUserQuestionnaireByCreationTime(String uid);

     public boolean deleteQuestionnaireToBin(int qid, boolean isShowed);
}
