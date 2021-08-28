package com.example.demo.Service.Impl;

import com.example.demo.Dao.SettingsDao;
import com.example.demo.Entity.QuestionnaireSettings;
import com.example.demo.Service.SettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SettingsServiceImpl implements SettingsService {
    @Autowired
    private SettingsDao settingsDao;

    @Override
    public QuestionnaireSettings selectSettings(int questionnaireID) {
        return settingsDao.selectSettings(questionnaireID);
    }

    @Override
    public void createSettings(QuestionnaireSettings questionnaireSettings) {
        settingsDao.createSettings(questionnaireSettings);
    }

    @Override
    public void updateSettings(QuestionnaireSettings questionnaireSettings) {
        settingsDao.updateSettings(questionnaireSettings);
    }
}
