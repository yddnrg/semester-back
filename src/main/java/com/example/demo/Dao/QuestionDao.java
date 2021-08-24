package com.example.demo.Dao;

import com.example.demo.Entity.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;
import java.util.Arrays;

@Mapper
public interface QuestionDao {
    @Options(useGeneratedKeys = false, keyProperty = "questionID", keyColumn = "questionID")
    public void createNewQuestion(Question question);

    public void deleteQuestion(String projectKey, int formItemId);

    public int countQuestionByProjectKey(String projectKey);

    public int selectBiggestSortByProjectKey(String projectKey);

    public Question selectQuestionByQuestionID(int questionID);

    public Question selectQuestionByProjectKeyAndItemId(@Param("projectKey") String projectKey, @Param("formItemId") int formItemId);

    public void updateQuestionSort(String projectKey, int formItemId, int questionSort);

    public void updateFormItemID(int questionID,int formItemID);

    public void updateQuestionInformation(String answer, String fillBlankAnswer, int highScore, int lowScore,
                                          int optionNumber, String questionOption, String questionType, String stem,
                                          int formItemId, String label, String defaultValue,
                                          boolean required, String placeholder, String regList, boolean showLabel,
                                          int span, boolean displayType, String projectKey, String expand);

    public ArrayList<Question> selectQuestionByProjectKey(String projectKey);

    public Integer getMaxFormItemId(String projectKey);
}
