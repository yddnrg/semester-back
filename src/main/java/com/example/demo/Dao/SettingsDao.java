package com.example.demo.Dao;

import com.example.demo.Entity.QuestionnaireSettings;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SettingsDao {
    public void createSettings(QuestionnaireSettings questionnaireSettings);

    public void updateSettings(QuestionnaireSettings questionnaireSettings);

    public QuestionnaireSettings selectSettings(int questionnaireID);
}
