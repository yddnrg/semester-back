package com.example.demo.Service;

import com.example.demo.Entity.Questionnaire;
import com.example.demo.Entity.User;

public interface QuestionnaireService {

     public void createQuestionnaire(Questionnaire questionnaire);

     public Questionnaire selectQuestionnaireByQuestionnaireID(int qid);

     public boolean updateQuestionnaireTitle(int qid, String title);

     public boolean updateQuestionnaireDescription(int qid, String description);
}
