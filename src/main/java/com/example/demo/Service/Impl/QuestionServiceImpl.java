package com.example.demo.Service.Impl;

import com.example.demo.Dao.QuestionDao;
import com.example.demo.Entity.Question;
import com.example.demo.Service.QuestionService;
import net.minidev.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    QuestionDao questionDao;

    @Override
    public Question createNewQuestion(Question question) {
        try {
            questionDao.createNewQuestion(question);
            return question;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean deleteQuestion(String projectKey, int formItemId) {
        try {
            questionDao.deleteQuestion(projectKey, formItemId);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public int countQuestionByProjectKey(String projectKey) {
        try {
            return questionDao.countQuestionByProjectKey(projectKey);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override
    public int selectBiggestSortByProjectKey(String projectKey) {
        try {
            return questionDao.selectBiggestSortByProjectKey(projectKey);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override
    public Question selectQuestionByQuestionID(int questionID) {
        try {
            return questionDao.selectQuestionByQuestionID(questionID);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void updateQuestionSort(String projectKey, int formItemId, int questionSort) {
        try {
            questionDao.updateQuestionSort(projectKey, formItemId, questionSort);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateFormItemID(int questionID, int formItemID) {
        try {
            questionDao.updateFormItemID(questionID, formItemID);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void updateQuestionInformation(String answer, String fillBlankAnswer,
                                          int highScore, int lowScore, int optionNumber, String questionOption, String questionType,
                                          String stem, int formItemId, String label, String defaultValue, boolean required,
                                          String placeholder, String regList, boolean showLabel, int span, boolean displayType,
                                          String projectKey, String expand) {
        try {
            questionDao.updateQuestionInformation(answer, fillBlankAnswer, highScore, lowScore,
                    optionNumber, questionOption, questionType, stem, formItemId, label,
                    defaultValue, required, placeholder, regList, showLabel, span, displayType,
                    projectKey, expand);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ArrayList<Question> selectQuestionByProjectKey(String projectKey) {
        try {
            return questionDao.selectQuestionByProjectKey(projectKey);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Integer getMaxFormItemId(String projectKey) {
        return questionDao.getMaxFormItemId(projectKey);
    }

    @Override
    public Question selectQuestionByProjectKeyAndFormItemId(String projectKey, int formItemId) {
        return questionDao.selectQuestionByProjectKeyAndItemId(projectKey, formItemId);
    }

    @Override
    public void copyQuestionnaireItem(int oldQid, int newQid) {
        List<Question> oldQuestionList = questionDao.selectQuestionByProjectKey(Integer.toString(oldQid));
        for (Question question : oldQuestionList) {
            Question newQuestion = new Question();
            newQuestion.setStem(question.getStem());
            newQuestion.setAnswer(question.getAnswer());
            newQuestion.setDefaultValue(question.getDefaultValue());
            newQuestion.setDisplayType(question.isDisplayType());
            newQuestion.setExpand(question.getExpand());
            newQuestion.setFillBlankAnswer(question.getFillBlankAnswer());
            newQuestion.setFormItemId(question.getFormItemId());
            newQuestion.setHighScore(question.getHighScore());
            newQuestion.setLabel(question.getLabel());
            newQuestion.setLowScore(question.getLowScore());
            newQuestion.setOptionNumber(question.getOptionNumber());
            newQuestion.setPlaceholder(question.getPlaceholder());
            newQuestion.setProjectKey(Integer.toString(newQid));
            newQuestion.setSpan(question.getSpan());
            newQuestion.setQuestionOption(question.getQuestionOption());
            newQuestion.setShowLabel(question.isShowLabel());
            newQuestion.setRequired(question.isRequired());
            newQuestion.setRegList(question.getRegList());
            newQuestion.setQuestionSort(question.getQuestionSort());
            newQuestion.setQuestionType(question.getQuestionType());

            questionDao.createNewQuestion(newQuestion);
        }
    }
}