package com.example.demo.Controller;

import com.example.demo.Entity.Questionnaire;
import com.example.demo.Entity.User;
import com.example.demo.Service.QuestionnaireService;
import com.example.demo.Service.UserService;
import com.example.demo.Vo.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin
public class QuestionnaireController {
    @Autowired
    private QuestionnaireService questionnaireService;

    @Autowired
    private UserService userService;


    @PostMapping("/api/createQuestionnaire")
    public Response createQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Response response = null;
        Questionnaire questionnaire = new Questionnaire();
        int QuestionnaireType = (int) reMap.get("questionnaireType");
        String Title = (String) reMap.get("title");
        String Description = (String) reMap.get("description");
        Map<String, Questionnaire> map = new HashMap<>();
        try {
            if (Title.isEmpty()) {
                response = Response.createByErrorMessage("未设置标题");
            } else {
                String uid = (String) request.getSession().getAttribute("uid");
                questionnaire.setQuestionnaireType(QuestionnaireType);
                questionnaire.setTitle(Title);
                questionnaire.setUserName(userService.selectUserByUserID(uid).getUserName());
                questionnaire.setStatus("未发布");
                questionnaire.setDescription(Description);
                questionnaire.setCreationTime(new Date());
                questionnaireService.createQuestionnaire(questionnaire);
                map.put("Questionnaire", questionnaire);
                response = Response.createBySuccess("成功创建问卷", map);

            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }


    @PostMapping("/api/questionnaire_info")
    public Response questionnaireInfo(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Response response = null;
        Map<String, Questionnaire> map = new HashMap<String, Questionnaire>();
        int qid = Integer.parseInt((String) reMap.get("qid"));

        try {
            Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(qid);
            map.put("questionnaire", questionnaire);
            response = Response.createBySuccess("成功获取问卷信息", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/updateQuestionnaire")
    public Response updateQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = Integer.parseInt((String) reMap.get("qid"));
        try {
            String Title = (String) reMap.get("title");
            String Description = (String) reMap.get("description");
            questionnaireService.updateQuestionnaireTitle(qid, Title);
            questionnaireService.updateQuestionnaireDescription(qid, Description);
            response = Response.createBySuccessMessage("成功修改图书信息");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/deleteQuestionnaire")
    public Response deleteQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = Integer.parseInt((String) reMap.get("qid"));
        try {
            if (questionnaireService.deleteQuestionnaire(qid) == false) {
                response = Response.createByErrorMessage("没有对应编号问卷");
            } else {
                response = Response.createBySuccessMessage("成功删除ID为" + qid + "的问卷");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaireLListByKeyWord")
    public Response questionnaireListByKeyWord(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        Map<String, ArrayList<Questionnaire>> map = new HashMap<>();
        String keyword = reMap.get("keyWord");
        try {
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.selectQuestionnaireByKeyWord(keyword);

            map.put("questionnaireList", questionnaireArrayList);
            response = Response.createBySuccess("成功查询问卷列表", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @GetMapping("/api/sortQuestionnaireByRecycled")
    public Response sortQuestionnaireByRecycled(HttpServletRequest request) {
        Response response = null;
        Map<String, ArrayList<Questionnaire>> map = new HashMap<>();
        try {
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.sortQuestionnaireByRecycled();

            map.put("questionnaireList", questionnaireArrayList);
            response = Response.createBySuccess("排序成功", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/copyQuestionnaire")
    public Response copyQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = Integer.parseInt((String) reMap.get("qid"));
        try {
            if (questionnaireService.copyQuestionnaire(qid) == false) {
                response = Response.createByErrorMessage("没有对应编号问卷");
            } else {
                response = Response.createBySuccessMessage("成功复制ID为" + qid + "的问卷");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }
}
