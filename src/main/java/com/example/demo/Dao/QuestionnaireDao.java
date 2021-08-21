package com.example.demo.Dao;

import com.example.demo.Entity.Questionnaire;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.jpa.repository.JpaRepository;

@Mapper
public interface QuestionnaireDao{

    public void createQuestionnaire(Questionnaire questionnaire);
}
