package com.example.demo.Controller;

import com.alibaba.fastjson.JSON;
import com.example.demo.Dao.QuestionDao;
import com.example.demo.Dao.RecycleDao;
import com.example.demo.Entity.Question;
import com.example.demo.Service.QuestionService;
import com.example.demo.Service.RecycleService;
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

    @Autowired
    RecycleService recycleService;

    SortUtil sortUtil = new SortUtil();

    @PostMapping("/api/questionnaire/create_question")
    public Response createNewQuestion(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;                                       //* not null
        Question question = new Question();
        Map<String, Question> map = new HashMap<>();
        String questionType = (String) reMap.get("type");       //*类型
        System.out.println(reMap);
        String stem = "stem";                       //*题干
        String questionOption = (String) reMap.get("questionOption");   //选择题
        String answer = (String) reMap.get("answer");                   //选择题
        String optionNumber = (String) reMap.get("optionNumber");       //选择题
        String highScore = (String) reMap.get("highScore");             //打分题
        String lowScore = (String) reMap.get("lowScore");               //打分题
        String fillBlankAnswer = (String) reMap.get("fillBlankAnswer"); //填空题
        int formItemId = (int) reMap.get("formItemId");
        String label = (String) reMap.get("label");
        String defaultValue = null;
        boolean required = (boolean) reMap.get("required");
        String placeholder = (String) reMap.get("placeholder");
        String regList = (String) reMap.get("reList");
        boolean showLabel = (boolean) reMap.get("showLabel");
        int span = (int) reMap.get("span");
        int score = 0;
        score = (int) reMap.get("score");
        String displayType = (String) reMap.get("displayType");
        int projectKey = Integer.parseInt((String) reMap.get("projectKey"));
        String expand = (String) reMap.get("expand");
//        Map<String, Object> tem = (Map<String, Object>) reMap.get("expand");
        try {
//            if (QuestionUtil.check(questionType, stem) == false) {
//                System.out.println("2");
//                response = Response.createByErrorMessage("未设置必要的信息,如题目类型或者题干");
//                return response;
//            } else if (questionType.equals("1")) {  //选择题
//                if (QuestionUtil.check(questionOption, answer, optionNumber) == false) {
//                    System.out.println("3");
//                    response = Response.createByErrorMessage("未设置必要的信息,如选项数量，选项，答案");
//                    return response;
//                }
//                System.out.println("4");
//                question.setQuestionOption(questionOption);
//                question.setAnswer(answer);
//                question.setOptionNumber(Integer.parseInt(optionNumber));
//            } else if (questionType.equals("2")) {
//                if (QuestionUtil.check(highScore, lowScore) == false) {
//                    System.out.println("5");
//                    response = Response.createByErrorMessage("未设置必要的信息,如最高分，最低分");
//                    return response;
//                }
//                System.out.println("6");
//                question.setHighScore(Integer.parseInt(highScore));
//                question.setLowScore(Integer.parseInt(lowScore));
//            } else if (questionType.equals("3")) {
//                if (QuestionUtil.check(fillBlankAnswer) == false) {
//                    System.out.println("7");
//                    response = Response.createByErrorMessage("未设置必要的信息,如填空题参考答案");
//                    return response;
//                }
//                System.out.println("8");
//                question.setFillBlankAnswer(fillBlankAnswer);
//            }
            question.setQuestionType(questionType);
            question.setStem(stem);
            question.setFormItemId(formItemId);
            question.setLabel(label);
            question.setDefaultValue(defaultValue);
            question.setRequired(required);
            question.setPlaceholder(placeholder);
            question.setRegList(regList);
            question.setShowLabel(showLabel);
            question.setSpan(span);
            question.setDisplayType(Boolean.parseBoolean(displayType));
            question.setProjectKey(projectKey);
            question.setScore(score);
            if(answer!=null && answer.length()!=0) {
                System.out.println(answer);
                question.setAnswer(answer);
            } else {
                question.setAnswer("");
            }

            System.out.println("10");
            if (questionService.countQuestionByProjectKey(projectKey) == 0) {
                question.setQuestionSort(sortUtil.getInitialSortPosition());
            } else {
                int biggestSort = questionService.selectBiggestSortByProjectKey(projectKey);
                question.setQuestionSort(sortUtil.calcSortPosition(biggestSort, 0));
            }
            question.setExpand(expand);
            questionService.createNewQuestion(question);
//            ArrayList<Question> questionList = questionService.selectQuestionByProjectKey(projectKey);
//            System.out.println("---");
//            for (int i = 1; i <= questionList.size(); i++) {
//                questionService.updateFormItemID(questionList.get(i-1).getQuestionID(), i);
//            }
            map.put("question", question);
            recycleService.delete(projectKey);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
            return response;
        }
        response = Response.createBySuccess("成功创建题目", map);
        return response;
    }

    @PostMapping("/api/questionnaire/delete_question")
    public Response deleteQuestion(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int projectKey = Integer.parseInt((String) reMap.get("projectKey"));
        int formItemId = (int) reMap.get("formItemId");
        System.out.println(projectKey);
        System.out.println(formItemId);
        try {
            if (questionService.deleteQuestion(projectKey, formItemId) == false) {
                response = Response.createByErrorMessage("执行失败");
            } else {
                response = Response.createBySuccessMessage("执行完成");
//                ArrayList<Question> questionList = questionService.selectQuestionByProjectKey(projectKey);
//                System.out.println("---");
//                for (int i = 1; i <= questionList.size(); i++) {
//                    questionService.updateFormItemID(questionList.get(i-1).getQuestionID(), i);
//                }
            }
            recycleService.delete(projectKey);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaire/get_max_formItemId")
    public Response getMaxFormItemId(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        int  projectKey =Integer.parseInt( reMap.get("projectKey"));
        Integer formItemId = 100;
        Map<String, Integer> map = new HashMap<>();
        System.out.println(projectKey);
        try {
            formItemId = questionService.getMaxFormItemId(projectKey);
            map.put("formItemId", formItemId);
            response = Response.createBySuccess("查询成功", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaire/sort")
    public Response sortQuestion(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        int projectKey = Integer.parseInt(reMap.get("projectKey"));
        int formItemId = Integer.parseInt(reMap.get("formItemId"));
        int beforePosition = Integer.parseInt(reMap.get("beforePosition"));
        int afterPosition = Integer.parseInt(reMap.get("afterPosition"));
        Map<String,Integer> map=new HashMap<>();
        try {
            int finalPosition = sortUtil.calcSortPosition(beforePosition, afterPosition);
            questionService.updateQuestionSort(projectKey, formItemId, finalPosition);
            map.put("sort",finalPosition);
            response = Response.createBySuccess("序列修改成功",map);
//            ArrayList<Question> questionList = questionService.selectQuestionByProjectKey(projectKey);
//            System.out.println("---");
//            for (int i = 1; i <= questionList.size(); i++) {
//                questionService.updateFormItemID(questionList.get(i-1).getQuestionID(), i);
//            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaire/update_question")
    public Response updateQuestionInformation(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        String questionType = (String) reMap.get("type");       //*类型
        String stem = "stem";                       //*题干
        String questionOption = (String) reMap.get("questionOption");   //选择题
        String answer = (String) reMap.get("answer");                   //选择题
        String optionNumber = (String) reMap.get("optionNumber");       //选择题
        String highScore = (String) reMap.get("highScore");             //打分题
        String lowScore = (String) reMap.get("lowScore");               //打分题
        String fillBlankAnswer = (String) reMap.get("fillBlankAnswer"); //填空题
        int formItemId = (int) reMap.get("formItemId");
        String label = (String) reMap.get("label");
        String defaultValue = null;
        boolean required = (boolean) reMap.get("required");
        String placeholder = (String) reMap.get("placeholder");
        String regList = (String) reMap.get("regList");
        boolean showLabel = (boolean) reMap.get("showLabel");
        int span = (int) reMap.get("span");
        String displayType = (String) reMap.get("displayType");
        int projectKey = Integer.parseInt((String) reMap.get("projectKey"));
//        Map<String, Object> tem = (Map<String, Object>) reMap.get("expand");
        String expand = (String) reMap.get("expand");
        int score = (int) reMap.get("score");
        try {
            if (optionNumber == null) optionNumber = "0";
            if (highScore == null) highScore = "0";
            if (lowScore == null) lowScore = "0";
            questionService.updateQuestionInformation(answer, fillBlankAnswer, Integer.parseInt(highScore),
                    Integer.parseInt(lowScore), Integer.parseInt(optionNumber), questionOption,
                    questionType, stem, formItemId, label,
                    defaultValue, required, placeholder, regList,
                    showLabel, span,
                    Boolean.parseBoolean(displayType), projectKey, expand, score);
            System.out.println(questionService.selectQuestionByProjectKeyAndFormItemId(projectKey,formItemId));
            response = Response.createBySuccessMessage("题目修改成功");
//            ArrayList<Question> questionList = questionService.selectQuestionByProjectKey(projectKey);
//            System.out.println("---");
//            for (int i = 1; i <= questionList.size(); i++) {
//                questionService.updateFormItemID(questionList.get(i-1).getQuestionID(), i);
//            }
            recycleService.delete(projectKey);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaire/list_question")
    public Response showQuestionList(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int projectKey = Integer.parseInt((String) reMap.get("projectKey"));
        Map<String, Object> map = new HashMap<>();
        try {
            List<Question> questionList = new ArrayList<>();

            questionList = questionService.selectQuestionByProjectKey(projectKey);
            map.put("questionList", questionList);
            response = Response.createBySuccess("题目列表", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

}
