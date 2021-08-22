package com.example.demo.Controller;

import com.alibaba.fastjson.JSON;
import com.example.demo.Dao.QuestionDao;
import com.example.demo.Entity.Question;
import com.example.demo.Service.QuestionService;
import com.example.demo.Util.QuestionUtil;
import com.example.demo.Util.SortUtil;
import com.example.demo.Vo.Response;
import net.minidev.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.relational.core.sql.In;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class QuestionController {
    @Autowired
    QuestionService questionService;

    SortUtil sortUtil = new SortUtil();
    @PostMapping("/api/questionnaire/create_question")
    public Response createNewQuestion(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;                                       //* not null
        Question question = new Question();
        Map<String, Question> map = new HashMap<>();
        String questionType = (String) reMap.get("questionType");       //*类型
        String stem = (String) reMap.get("stem");                       //*题干
        String questionOption = (String) reMap.get("questionOption");   //选择题
        String answer = (String) reMap.get("answer");                   //选择题
        String optionNumber = (String) reMap.get("optionNumber");       //选择题
        String highScore = (String) reMap.get("highScore");             //打分题
        String lowScore = (String) reMap.get("lowScore");               //打分题
        String fillBlankAnswer = (String) reMap.get("fillBlankAnswer"); //填空题
        String formItemId = (String) reMap.get("formItemId");
        String label = (String) reMap.get("label");
        String defaultValue = (String) reMap.get("defaultValue");
        String required = (String) reMap.get("required");
        String placeholder = (String) reMap.get("placeholder");
        String regList = (String) reMap.get("regList");
        String showLabel = (String) reMap.get("showLabel");
        String span = (String) reMap.get("span");
        String displayType = (String) reMap.get("displayType");
        String projectKey = (String) reMap.get("projectKey");
//        Map<String, Object> tem = (Map<String, Object>) reMap.get("expand");
        String expand = (String) reMap.get("expand");
        try {
            if(QuestionUtil.check(questionType,stem)==false) {
                    response = Response.createByErrorMessage("未设置必要的信息,如题目类型或者题干");
                    return response;
            }
            else if(questionType.equals("1")) {  //选择题
                if(QuestionUtil.check(questionOption, answer, optionNumber)==false) {
                    response = Response.createByErrorMessage("未设置必要的信息,如选项数量，选项，答案");
                    return response;
                }
                question.setQuestionOption(questionOption);
                question.setAnswer(answer);
                question.setOptionNumber(Integer.parseInt(optionNumber));
            }
            else if(questionType.equals("2")) {
                if(QuestionUtil.check(highScore, lowScore)==false) {
                    response = Response.createByErrorMessage("未设置必要的信息,如最高分，最低分");
                    return response;
                }
                question.setHighScore(Integer.parseInt(highScore));
                question.setLowScore(Integer.parseInt(lowScore));
            }
            else if(questionType.equals("3")) {
                if(QuestionUtil.check(fillBlankAnswer)==false) {
                    response = Response.createByErrorMessage("未设置必要的信息,如填空题参考答案");
                    return response;
                }
                question.setFillBlankAnswer(fillBlankAnswer);
            }
            question.setQuestionType(Integer.parseInt(questionType));
            question.setStem(stem);
            question.setFormItemId(Integer.parseInt(formItemId));
            question.setLabel(label);
            question.setDefaultValue(defaultValue);
            question.setRequired(Boolean.parseBoolean(required));
            question.setPlaceholder(placeholder);
            question.setRegList(regList);
            question.setShowLabel(Boolean.parseBoolean(showLabel));
            question.setSpan(Integer.parseInt(span));
            question.setDisplayType(Boolean.parseBoolean(displayType));
            question.setProjectKey(projectKey);
            if(questionService.countQuestionByProjectKey(projectKey)==0) {
                question.setQuestionSort(sortUtil.getInitialSortPosition());
            } else {
                int  biggestSort = questionService.selectBiggestSortByProjectKey(projectKey);
                question.setQuestionSort(sortUtil.calcSortPosition(biggestSort,0));
            }
            question.setExpand(expand);
            questionService.createNewQuestion(question);
            map.put("question", question);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
            return response;
        }
        response = Response.createBySuccess("成功创建题目",map);
        return response;
    }

    @PostMapping("/api/questionnaire/delete_question")
    public Response deleteQuestion(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        int questionID =  Integer.parseInt(reMap.get("questionID"));
        try{
            if(questionService.deleteQuestion(questionID)==false) {
                response = Response.createByErrorMessage("执行失败");
            }
            else {
                response = Response.createBySuccessMessage("执行完成");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }
    @PostMapping("/api/questionnaire/sort")
    public Response sortQuestion(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        String projectKey = reMap.get("projectKey");
        int questionID = Integer.parseInt(reMap.get("questionID"));
        int beforePosition = Integer.parseInt(reMap.get("beforePosition"));
        int afterPosition = Integer.parseInt(reMap.get("afterPosition"));
        try{
            int finalPosition = sortUtil.calcSortPosition(beforePosition,afterPosition);
            questionService.updateQuestionSort(questionID,finalPosition);
            response = Response.createBySuccessMessage("序列修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaire/update_question")
    public Response updateQuestionInformation(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        String questionType = (String) reMap.get("questionType");       //*类型
        String stem = (String) reMap.get("stem");                       //*题干
        String questionOption = (String) reMap.get("questionOption");   //选择题
        String answer = (String) reMap.get("answer");                   //选择题
        String optionNumber = (String) reMap.get("optionNumber");       //选择题
        String highScore = (String) reMap.get("highScore");             //打分题
        String lowScore = (String) reMap.get("lowScore");               //打分题
        String fillBlankAnswer = (String) reMap.get("fillBlankAnswer"); //填空题
        String formItemId = (String) reMap.get("formItemId");
        String label = (String) reMap.get("label");
        String defaultValue = (String) reMap.get("defaultValue");
        String required = (String) reMap.get("required");
        String placeholder = (String) reMap.get("placeholder");
        String regList = (String) reMap.get("regList");
        String showLabel = (String) reMap.get("showLabel");
        String span = (String) reMap.get("span");
        String displayType = (String) reMap.get("displayType");
        String projectKey = (String) reMap.get("projectKey");
//        Map<String, Object> tem = (Map<String, Object>) reMap.get("expand");
        String expand = (String) reMap.get("expand");
        String questionSort = (String) reMap.get("questionSort");
        try {
            if(optionNumber==null) optionNumber = "0";
            if(highScore==null) highScore="0";
            if(lowScore==null) lowScore="0";
            questionService.updateQuestionInformation(answer, fillBlankAnswer, Integer.parseInt(highScore),
                    Integer.parseInt(lowScore),Integer.parseInt(optionNumber), questionOption,
                    Integer.parseInt(questionType), stem, Integer.parseInt(formItemId), label,
                    defaultValue, Boolean.parseBoolean(required), placeholder, regList,
                    Boolean.parseBoolean(showLabel), Integer.parseInt(span),
                    Boolean.parseBoolean(displayType), projectKey, Integer.parseInt(questionSort), expand);
            response = Response.createBySuccessMessage("题目修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaire/list_question")
    public Response showQuestionList(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        String projectKey = (String) reMap.get("projectKey");
        Map<String, Object> map = new HashMap<>();
        try{
            List<Question> questionList = new ArrayList<>();
            questionList = questionService.selectQuestionByProjectKey(projectKey);
            map.put("题目列表",questionList);
            response = Response.createBySuccess("题目列表",map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }
}
