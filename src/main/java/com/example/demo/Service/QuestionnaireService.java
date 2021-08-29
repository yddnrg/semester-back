package com.example.demo.Service;

import com.example.demo.Entity.Questionnaire;
import com.example.demo.Entity.User;

import java.util.ArrayList;
import java.util.Date;

public interface QuestionnaireService {

     public void createQuestionnaire(Questionnaire questionnaire);

     public Integer getNowQuestionnaireId(String uid);

     public Questionnaire selectQuestionnaireByQuestionnaireID(int qid);

     public boolean updateQuestionnaireTitle(int qid, String title);

     public boolean updateQuestionnaireDescription(int qid, String description);

     public boolean deleteQuestionnaire(int qid);

     public ArrayList<Questionnaire> selectQuestionnaireByKeyWord(String keyword,String userID);

     public ArrayList<Questionnaire> sortQuestionnaireByRecycled(String userID);

     public boolean copyQuestionnaire(int qid,String uid);

     public ArrayList<Questionnaire> selectQuestionnaireByUserName(String userName);

     public ArrayList<Questionnaire> sortQuestionnaireByCreationTime(String userID);

     public boolean deleteQuestionnaireToBin(int qid, boolean isShowed);

     public boolean emptyBin(String userID, boolean isShowed);

     public boolean updateQuestionnaireStatus(int qid, int status);

     public boolean updateQuestionnaireOnlyOnce(int qid, boolean onlyOnce);

     public boolean updateQuestionnaireCreationTime(int qid, Date creationTime);

     public boolean updateQuestionnaireShowNum(int qid, boolean showNum);
}
