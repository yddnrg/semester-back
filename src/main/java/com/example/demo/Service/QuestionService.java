package com.example.demo.Service;

import com.example.demo.Entity.Question;
import net.minidev.json.JSONObject;

import java.util.ArrayList;

public interface QuestionService {
    public Question createNewQuestion(Question question);

    public boolean deleteQuestion(String projectKey, int formItemId);

    public int countQuestionByProjectKey(String projectKey);

    public int selectBiggestSortByProjectKey(String projectKey);

    public Question selectQuestionByQuestionID(int questionID);

    public void updateQuestionSort(String projectKey, int formItemId, int questionSort);

    public void updateQuestionInformation(String answer, String fillBlankAnswer, int highScore, int lowScore,
                                          int optionNumber, String questionOption, int questionType, String stem,
                                          int formItemId, String label, String defaultValue,
                                          boolean required, String placeholder, String regList, boolean showLabel,
                                          int span, boolean displayType, String projectKey, int questionSort, String expand);

    public ArrayList<Question> selectQuestionByProjectKey(String projectKey);

    public Integer getMaxFormItemId(String projectKey);
}
