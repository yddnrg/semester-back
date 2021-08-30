package com.example.demo.Controller;

import com.example.demo.Entity.*;
import com.example.demo.Service.*;
import com.example.demo.Util.SecretKeyUtil;
import com.example.demo.Vo.Response;
import com.fasterxml.jackson.annotation.JsonFormat;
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
    private KeyService keyService;

    @Autowired
    private UserService userService;

    @Autowired
    private SettingsService settingsService;

    @Autowired
    private RecycleService recycleService;

    SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @PostMapping("/api/createQuestionnaire")
    public Response createQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Response response = null;
        Questionnaire questionnaire = new Questionnaire();
        int QuestionnaireType = (int) reMap.get("questionnaireType");
        String Title = (String) reMap.get("title");
        String Description = (String) reMap.get("description");
        Map<String, Questionnaire> map = new HashMap<>();
        int qid = 0;
        try {
            if (Title.isEmpty()) {
                response = Response.createByErrorMessage("未设置标题");
            } else {
                String uid = (String) request.getSession().getAttribute("uid");
                if (QuestionnaireType == 0) {
                    questionnaire.setQuestionnaireType(QuestionnaireType);
                    questionnaire.setTitle(Title);
                    questionnaire.setUserName(uid);
                    questionnaire.setStatus(0);
                    questionnaire.setOnlyOnce(false);
                    questionnaire.setDescription(Description);
                    questionnaire.setCreationTime(new Date());
                    questionnaire.setShowed(true);
                    questionnaire.setShowNum(false);
                    System.out.println(questionnaire.getQuestionnaireID());
                    questionnaireService.createQuestionnaire(questionnaire);
                    System.out.println("id");
                    qid = questionnaireService.getNowQuestionnaireId(uid);
                    questionnaire.setQuestionnaireID(qid);

                    Key key = new Key();
                    key.setSecretKey("");
                    key.setQuestionnaireID(qid);
                    keyService.createKey(key);

                    QuestionnaireSettings questionnaireSettings = new QuestionnaireSettings();
                    questionnaireSettings.setQuestionnaireID(qid);
                    questionnaireSettings.setMaxNum(0);
                    questionnaireSettings.setEndDate(null);
                    questionnaireSettings.setStartDate(null);
                    settingsService.createSettings(questionnaireSettings);

                    map.put("Questionnaire", questionnaire);
                } else {
                    questionnaireService.copyQuestionnaire(QuestionnaireType,uid);
                    qid = questionnaireService.getNowQuestionnaireId(uid);
                    Date creationTime = new Date();
                    questionnaireService.updateQuestionnaireCreationTime(qid, creationTime);
                    int status = 0;
                    questionnaireService.updateQuestionnaireStatus(qid, status);
                    questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(qid);
                    map.put("Questionnaire", questionnaire);

                    Key key = new Key();
                    key.setSecretKey("");
                    System.out.println(qid);
                    key.setQuestionnaireID(qid);

                    keyService.createKey(key);

                    QuestionnaireSettings questionnaireSettings;
                    questionnaireSettings = settingsService.selectSettings(QuestionnaireType);
                    questionnaireSettings.setQuestionnaireID(qid);
                    settingsService.createSettings(questionnaireSettings);
                }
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
        Map<String, Object> map = new HashMap<String, Object>();
        int qid = (int) reMap.get("qid");
        System.out.println(qid);
        try {
            Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(qid);
            if (questionnaire.isShowed() == false) {
                response = Response.createByErrorMessage("没有对应编号问卷");
            } else {
                System.out.println(questionnaire);
                QuestionnaireSettings questionnaireSettings = settingsService.selectSettings(qid);

                map.put("Questionnaire", questionnaire);
                map.put("Settings", questionnaireSettings);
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

    @PostMapping("api/change_onlyOnce")
    public Response updateOnlyOnce(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = Integer.parseInt((String) reMap.get("qid"));
        boolean onlyOnce = (boolean) reMap.get("onlyOnce");
        try {
            questionnaireService.updateQuestionnaireOnlyOnce(qid, onlyOnce);
            response = Response.createBySuccessMessage("成功修改问卷最大填写次数");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/deleteQuestionnaire")
    public Response deleteQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = (int) reMap.get("qid");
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
            if (questionnaireService.deleteQuestionnaireToBin(qid, false) == false) {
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
            if (questionnaireService.emptyBin(userID, false) == true) {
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
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.selectQuestionnaireByKeyWord(keyword, userID);
            ArrayList<Questionnaire> list = new ArrayList<>();
            for (int i = 0; i < questionnaireArrayList.size(); i++) {
                if (questionnaireArrayList.get(i).isShowed() == true) {
                    list.add(questionnaireArrayList.get(i));
                }
            }
            map.put("questionnaireList", list);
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
            ArrayList<Questionnaire> list = new ArrayList<>();
            for (int i = 0; i < questionnaireArrayList.size(); i++) {
                if (questionnaireArrayList.get(i).isShowed() == true) {
                    list.add(questionnaireArrayList.get(i));
                }
            }
            map.put("questionnaireList", list);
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
            ArrayList<Questionnaire> list = new ArrayList<>();
            for (int i = 0; i < questionnaireArrayList.size(); i++) {
                if (questionnaireArrayList.get(i).isShowed() == true) {
                    list.add(questionnaireArrayList.get(i));
                }
            }
            map.put("questionnaireList", list);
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
        Map<String, ArrayList<ReturnQuestionnaire>> map = new HashMap<>();
        try {
            String userID = (String) request.getSession().getAttribute("uid");
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.sortQuestionnaireByCreationTime(userID);
            ArrayList<ReturnQuestionnaire> list = new ArrayList<>();
            for (int i = 0; i < questionnaireArrayList.size(); i++) {
                if (questionnaireArrayList.get(i).isShowed() == true) {
                    Questionnaire questionnaire = questionnaireArrayList.get((i));
                    ReturnQuestionnaire returnQuestionnaire = new ReturnQuestionnaire();
                    returnQuestionnaire.setQuestionnaireID(questionnaire.getQuestionnaireID());
                    returnQuestionnaire.setQuestionnaireType(questionnaire.getQuestionnaireType());
                    returnQuestionnaire.setCreationTime(questionnaire.getCreationTime());
                    returnQuestionnaire.setDescription(questionnaire.getDescription());
                    returnQuestionnaire.setRecycled(questionnaire.getRecycled());
                    returnQuestionnaire.setReleaseTime(questionnaire.getReleaseTime());
                    returnQuestionnaire.setUserName(questionnaire.getUserName());
                    returnQuestionnaire.setStatus(questionnaire.getStatus());
                    returnQuestionnaire.setShowed(questionnaire.isShowed());
                    returnQuestionnaire.setTitle(questionnaire.getTitle());
                    returnQuestionnaire.setNumber(recycleService.peopleNumber(questionnaire.getQuestionnaireID()));
                    list.add(returnQuestionnaire);
                }
            }
            map.put("questionnaireList", list);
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
        Map<String, Object> map = new HashMap<>();
        try {
            if (questionnaireService.copyQuestionnaire(qid,(String) request.getSession().getAttribute("uid")) == false) {
                response = Response.createByErrorMessage("没有对应编号问卷");
            } else {
                String title = questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getTitle();
                questionnaireService.updateQuestionnaireTitle(questionnaireService.getNowQuestionnaireId(questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getUserName()), title + "_副本");
                Date creationTime = new Date();
                questionnaireService.updateQuestionnaireCreationTime(questionnaireService.getNowQuestionnaireId(questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getUserName()), creationTime);
                int status = 0;
                questionnaireService.updateQuestionnaireStatus(questionnaireService.getNowQuestionnaireId(questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getUserName()), status);
                Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(questionnaireService.getNowQuestionnaireId(questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getUserName()));
                map.put("questionnaire", questionnaire);

                Key key = new Key();
                key.setSecretKey("");
                key.setQuestionnaireID(questionnaireService.getNowQuestionnaireId(questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getUserName()));
                keyService.createKey(key);

                QuestionnaireSettings questionnaireSettings;
                questionnaireSettings = settingsService.selectSettings(qid);
                questionnaireSettings.setQuestionnaireID(questionnaireService.getNowQuestionnaireId(questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getUserName()));
                settingsService.createSettings(questionnaireSettings);
                response = Response.createBySuccess("成功复制ID为" + qid + "的问卷", map);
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
        ;
        try {
            if (questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getStatus() == 1) {
                response = Response.createByErrorMessage("问卷已发布");
            } else {
                questionnaireService.updateQuestionnaireStatus(qid, 1);

                response = Response.createBySuccessMessage("成功发布问卷");

            }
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
            if (questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getStatus() == 0) {
                response = Response.createByErrorMessage("问卷已停止");
            } else {
                questionnaireService.updateQuestionnaireStatus(qid, 0);
                response = Response.createBySuccessMessage("成功停止问卷");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/previewQuestionnaire")
    public Response previewQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        Map<String, Object> map = new HashMap<>();
        int qid = Integer.parseInt((String) reMap.get("qid"));
        try {
            Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(qid);
            map.put("questionnaire", questionnaire);
            ArrayList<Question> questionArrayList = questionService.selectQuestionByProjectKey(qid);
            map.put("questionList", questionArrayList);
            response = Response.createBySuccess("成功预览问卷", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/getSecretKeyAndStatusByQuestionnaireID")
    public Response getSecretKeyByQuestionnaireID(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = Integer.parseInt((String) reMap.get("qid"));
        Map<String, Object> map = new HashMap<>();
        try {
            String secretKey = keyService.selectKeyByQuestionnaireID(qid);
            map.put("secretKey", secretKey);
            int status = questionnaireService.selectQuestionnaireByQuestionnaireID(qid).getStatus();
            map.put("status", status);
            response = Response.createBySuccess("获取密钥和状态成功", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/updateSecretKeyByQuestionnaireID")
    public Response updateSecretKeyByQuestionnaireID(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = Integer.parseInt((String) reMap.get("qid"));
        Map<String, Object> map = new HashMap<>();
        try {
            String secretKey = SecretKeyUtil.getSecretKey();
            while (keyService.checkKey(secretKey) != null) {
                secretKey = SecretKeyUtil.getSecretKey();
            }
            keyService.updateSecretKey(qid, secretKey);
            map.put("secretKey", secretKey);
            response = Response.createBySuccess("重置密钥成功", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/changeSettings")
    public Response updateSettings(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = Integer.parseInt((String) reMap.get("qid"));
        String tmpStartDate = (String) reMap.get("startDate");
        String tmpEndDate = (String) reMap.get("endDate");
        int maxNum = (int) reMap.get("maxNum");
        try {
            Date startDate;
            Date endDate;
            if (tmpStartDate == null) {
                startDate = null;
            } else {
                startDate = df.parse(tmpStartDate);
            }
            if (tmpEndDate == null) {
                endDate = null;
            } else {
                endDate = df.parse(tmpEndDate);
            }
            QuestionnaireSettings questionnaireSettings = new QuestionnaireSettings();
            questionnaireSettings.setQuestionnaireID(qid);
            questionnaireSettings.setMaxNum(maxNum);
            questionnaireSettings.setStartDate(startDate);
            questionnaireSettings.setEndDate(endDate);
            settingsService.updateSettings(questionnaireSettings);
            response = Response.createBySuccessMessage("修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @GetMapping("/api/questionnaireListInBin")
    public Response questionnaireListInBin(HttpServletRequest request) {
        Response response = null;
        Map<String, ArrayList<Questionnaire>> map = new HashMap<>();
        String userName = (String) request.getSession().getAttribute("uid");
        try {
            ArrayList<Questionnaire> questionnaireArrayList = questionnaireService.selectQuestionnaireByUserName(userName);
            ArrayList<Questionnaire> list = new ArrayList<>();
            for (int i = 0; i < questionnaireArrayList.size(); i++) {
                if (questionnaireArrayList.get(i).isShowed() == false) {
                    list.add(questionnaireArrayList.get(i));
                }
            }
            map.put("questionnaireList", list);
            response = Response.createBySuccess("成功查询个人回收站问卷列表", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/recoverQuestionnaire")
    public Response recoverQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = (int) reMap.get("qid");
        try {
            if (questionnaireService.deleteQuestionnaireToBin(qid, true) == false) {
                response = Response.createByErrorMessage("没有对应编号问卷");
            } else {

                response = Response.createBySuccessMessage("成功恢复ID为" + qid + "的问卷");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/decode")
    public Response decode(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        String secretKey = (String) reMap.get("secretKey");
        Map<String, Integer> map = new HashMap<>();
        try {
            int qid = keyService.selectQuestionnaireIDByKey(secretKey);
            map.put("qid", qid);
            response = Response.createBySuccess("解密成功", map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/updateQuestionnaireShowNum")
    public Response updateQuestionnaireShowNum(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int qid = Integer.parseInt((String) reMap.get("qid"));
        boolean showNum=(boolean) reMap.get("showNum");
        try {
            questionnaireService.updateQuestionnaireShowNum(qid,showNum);
            response = Response.createBySuccessMessage("修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }
}
