package com.example.demo.Dao;

import com.example.demo.Entity.Questionnaire;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.springframework.data.jpa.repository.JpaRepository;

@Mapper
public interface QuestionnaireDao{

    @Options(useGeneratedKeys = false, keyProperty = "questionnaireID", keyColumn = "questionnaireID")
    public void createQuestionnaire(Questionnaire questionnaire);

    public Questionnaire selectQuestionnaireByQuestionnaireID(int qid);

    public boolean updateQuestionnaireTitle(int qid, String title);

    public boolean updateQuestionnaireDescription(int qid, String description);
}
