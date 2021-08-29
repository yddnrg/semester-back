package com.example.demo.Dao;

import com.example.demo.Entity.Questionnaire;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.Date;


@Mapper
public interface QuestionnaireDao{

    @Options(useGeneratedKeys = false, keyProperty = "questionnaireID", keyColumn = "questionnaireID")
    public void createQuestionnaire(Questionnaire questionnaire);

    public Questionnaire selectQuestionnaireByQuestionnaireID(int qid);

    public boolean updateQuestionnaireTitle(int qid, String title);

    public boolean updateQuestionnaireDescription(int qid, String description);

    public boolean deleteQuestionnaire(int qid);

    public ArrayList<Questionnaire> selectQuestionnaireByKeyWord(String keyword,String userID);

    public ArrayList<Questionnaire> sortQuestionnaireByRecycled(String userID);

    @Options(useGeneratedKeys = false, keyProperty = "questionnaireID", keyColumn = "questionnaireID")
    public boolean copyQuestionnaire(int qid);

    public Integer getNowQuestionnaireId(String uid);

    public ArrayList<Questionnaire> selectQuestionnaireByUserName(String userName);

    public ArrayList<Questionnaire> sortQuestionnaireByCreationTime(String userID);

    public boolean deleteQuestionnaireToBin(int qid, boolean isShowed);

    public boolean emptyBin(String userID, boolean isShowed);

    public boolean updateQuestionnaireStatus(int qid, int status);

    public boolean updateQuestionnaireOnlyOnce(int qid, boolean onlyOnce);

    public boolean updateQuestionnaireCreationTime(int qid, Date creationTime);

    public boolean updateQuestionnaireShowNum(int qid, boolean showNum);
}
