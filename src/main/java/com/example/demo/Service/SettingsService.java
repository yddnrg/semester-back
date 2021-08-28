package com.example.demo.Service;

import com.example.demo.Entity.QuestionnaireSettings;

public interface SettingsService {
    public QuestionnaireSettings selectSettings(int questionnaireID);

    public void createSettings(QuestionnaireSettings questionnaireSettings);

    public void updateSettings(QuestionnaireSettings questionnaireSettings);
}
