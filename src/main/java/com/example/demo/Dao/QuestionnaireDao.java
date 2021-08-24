package com.example.demo.Dao;

import com.example.demo.Entity.Questionnaire;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;

@Mapper
public interface QuestionnaireDao{

    @Options(useGeneratedKeys = false, keyProperty = "questionnaireID", keyColumn = "questionnaireID")
    public void createQuestionnaire(Questionnaire questionnaire);

    public Questionnaire selectQuestionnaireByQuestionnaireID(int qid);

    public boolean updateQuestionnaireTitle(int qid, String title);

    public boolean updateQuestionnaireDescription(int qid, String description);

    public boolean deleteQuestionnaire(int qid);

    public ArrayList<Questionnaire> selectQuestionnaireByKeyWord(String keyword);

    public ArrayList<Questionnaire> sortQuestionnaireByRecycled();

    @Options(useGeneratedKeys = false, keyProperty = "questionnaireID", keyColumn = "questionnaireID")
    public boolean copyQuestionnaire(int qid);

    public Integer getNowQuestionnaireId(String uid);

    public ArrayList<Questionnaire> selectQuestionnaireByUserName(String userName);

    public ArrayList<Questionnaire> sortUserQuestionnaireByCreationTime(String userName);

    public boolean deleteQuestionnaireToBin(int qid, boolean isShowed);
}
