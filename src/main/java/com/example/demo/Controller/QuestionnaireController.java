package com.example.demo.Controller;

import com.example.demo.Entity.Question;
import com.example.demo.Entity.Questionnaire;
import com.example.demo.Entity.User;
import com.example.demo.Service.QuestionService;
import com.example.demo.Service.QuestionnaireService;
import com.example.demo.Service.UserService;
import com.example.demo.Util.SecretKeyUtil;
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
    private QuestionService questionService;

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
        int qid=0;
        try {
            if (Title.isEmpty()) {
                response = Response.createByErrorMessage("未设置标题");
            } else {
                String uid = (String) request.getSession().getAttribute("uid");
                questionnaire.setQuestionnaireType(QuestionnaireType);
                questionnaire.setTitle(Title);
                questionnaire.setUserName(uid);
                questionnaire.setStatus(0);
                questionnaire.setDescription(Description);
                questionnaire.setCreationTime(new Date());
                questionnaire.setShowed(true);
                questionnaire.setSecretKey(SecretKeyUtil.getSecretKey());
                System.out.println(questionnaire.getQuestionnaireID());
                questionnaireService.createQuestionnaire(questionnaire);

                System.out.println("id");
                qid=questionnaireService.getNowQuestionnaireId(uid);
                questionnaire.setQuestionnaireID(qid);
                map.put("Questionnaire", questionnaire);
                response = Response.createBySuccess("成功创建问卷", map);

            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }


    @PostMapping("/api/questionnaire_info/{secretKey}")
    public Response questionnaireInfo(HttpServletRequest request, @RequestBody Map<String, Object> reMap,@PathVariable("secretKey") String secretKey) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Response response = null;
        Map<String, Questionnaire> map = new HashMap<String, Questionnaire>();
        int qid = Integer.parseInt((String) reMap.get("qid"));
        System.out.println(qid);
        try {
            Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(qid);
            if(questionnaire.isShowed()==false){
                response = Response.createByErrorMessage("没有对应编号问卷");
            }else {
                System.out.println(questionnaire);
                map.put("Questionnaire", questionnaire);
                response = Response.createBySuccess("成功获取问卷信息", map);
            }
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
            System.out.println();
            questionnaireService.updateQuestionnaireTitle(qid, Title);
            questionnaireService.updateQuestionnaireDescription(qid, Description);
            response = Response.createBySuccessMessage("成功修改信息");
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

    @PostMapping("/api/deleteQuestionnaireToBin")
    public Response deleteQuestionnaireToBin(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = (int) reMap.get("qid");
        try {
            if (questionnaireService.deleteQuestionnaireToBin(qid,false) == false) {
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

    @GetMapping("/api/emptyBin")
    public Response emptyBin(HttpServletRequest request) {
        Response response = null;
        Map<String, ArrayList<Questionnaire>> map = new HashMap<>();
        try {
            String userID = (String) request.getSession().getAttribute("uid");
            if(questionnaireService.emptyBin(userID,false)==true) {
                response = Response.createBySuccessMessage("成功清空回收站");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaireListByKeyWord")
    public Response questionnaireListByKeyWord(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        Map<String, ArrayList<Questionnaire>> map = new HashMap<>();
        String keyword = reMap.get("keyWord");
        try {
            String userID = (String) request.getSession().getAttribute("uid");
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.selectQuestionnaireByKeyWord(keyword,userID);
            for(int i=0;i<questionnaireArrayList.size();i++){
                if(questionnaireArrayList.get(i).isShowed()==false){
                    questionnaireArrayList.remove(i);
                }
            }
            map.put("questionnaireList", questionnaireArrayList);
            response = Response.createBySuccess("成功查询问卷列表", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaireListByUserName")
    public Response questionnaireListByKeyUserName(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        Map<String, ArrayList<Questionnaire>> map = new HashMap<>();
        String userName = reMap.get("userName");
        try {
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.selectQuestionnaireByUserName(userName);
            for(int i=0;i<questionnaireArrayList.size();i++){
                if(questionnaireArrayList.get(i).isShowed()==false){
                    questionnaireArrayList.remove(i);
                }
            }
            map.put("questionnaireList", questionnaireArrayList);
            response = Response.createBySuccess("成功查询个人问卷列表", map);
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
            String userID = (String) request.getSession().getAttribute("uid");
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.sortQuestionnaireByRecycled(userID);
            for(int i=0;i<questionnaireArrayList.size();i++){
                if(questionnaireArrayList.get(i).isShowed()==false){
                    questionnaireArrayList.remove(i);
                }
            }
            map.put("questionnaireList", questionnaireArrayList);
            response = Response.createBySuccess("排序成功", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @GetMapping("/api/sortQuestionnaireByCreationTime")
    public Response sortQuestionnaireByCreationTime(HttpServletRequest request) {
        Response response = null;
        Map<String, ArrayList<Questionnaire>> map = new HashMap<>();
        try {
            String userID = (String) request.getSession().getAttribute("uid");
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.sortQuestionnaireByCreationTime(userID);
            for(int i=0;i<questionnaireArrayList.size();i++){
                if(questionnaireArrayList.get(i).isShowed()==false){
                    questionnaireArrayList.remove(i);
                }
            }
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
        int qid = (int) reMap.get("qid");
        try {
            if (questionnaireService.copyQuestionnaire(qid) == false) {
                response = Response.createByErrorMessage("没有对应编号问卷");
            } else {
                String title=questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getTitle();
                questionnaireService.updateQuestionnaireTitle(questionnaireService.getNowQuestionnaireId(questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getUserName()),title+"_副本");
                response = Response.createBySuccessMessage("成功复制ID为" + qid + "的问卷");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/startQuestionnaire")
    public Response startQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = (int) reMap.get("qid");
        try {
            questionnaireService.updateQuestionnaireStatus(qid,1);
            response = Response.createBySuccessMessage("成功发布问卷");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/closeQuestionnaire")
    public Response closeQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
//        int qid = Integer.parseInt((String) reMap.get("qid"));
        int qid = (int) reMap.get("qid");
        try {
            questionnaireService.updateQuestionnaireStatus(qid,0);
            response = Response.createBySuccessMessage("成功停止问卷");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/previewQuestionnaire")
    public Response previewQuestionnaire(HttpServletRequest request, @RequestBody Map<String, String> reMap) {
        Response response = null;
        Map<String, Object> map = new HashMap<>();
        int qid = Integer.parseInt((String) reMap.get("qid"));
        try {
            Questionnaire questionnaire= questionnaireService.selectQuestionnaireByQuestionnaireID(qid);
            map.put("questionnaire", questionnaire);
            ArrayList<Question> questionArrayList = questionService.selectQuestionByProjectKey(qid);
            map.put("questionList",questionArrayList);
            response = Response.createBySuccess("成功预览问卷", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }
}
