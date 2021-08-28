package com.example.demo.Service;

import com.example.demo.Entity.Question;
import com.example.demo.Entity.Recycle;
import net.minidev.json.JSONObject;

import java.util.ArrayList;

public interface QuestionService {
    public Question createNewQuestion(Question question);

    public boolean deleteQuestion(int projectKey, int formItemId);

    public int countQuestionByProjectKey(int projectKey);

    public int selectBiggestSortByProjectKey(int projectKey);

    public Question selectQuestionByQuestionID(int questionID);

    public void updateQuestionSort(int projectKey, int formItemId, int questionSort);

    public void updateFormItemID(int questionID, int formItemID);

    public void updateExpand(int questionID, String expand);

    public void updateQuestionInformation(String answer, String fillBlankAnswer, int highScore, int lowScore,
                                          int optionNumber, String questionOption, String questionType, String stem,
                                          int formItemId, String label, String defaultValue,
                                          boolean required, String placeholder, String regList, boolean showLabel,
                                          int span, boolean displayType, int projectKey,String expand, int score);

    public ArrayList<Question> selectQuestionByProjectKey(int projectKey);

    public Integer getMaxFormItemId(int projectKey);

    public Question selectQuestionByProjectKeyAndFormItemId(int projectKey, int formItemId);

    public void copyQuestionnaireItem(int oldQid,int newQid);

}
