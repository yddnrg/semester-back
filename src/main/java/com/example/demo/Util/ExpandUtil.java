package com.example.demo.Util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpandUtil {


    public static ArrayList<String> getOptions(String expand) {
//        boolean type = (question.getQuestionType().equals("RADIO"))
//                ||(question.getQuestionType().equals("CHECKBOX"))||(question.getQuestionType().equals("SELECT"));
//        if(!type) {
//            return null;
//        }
        JSONObject jsonObject = JSONObject.parseObject(expand);
        String code = jsonObject.getString("options");
        JSONArray json = JSONArray.parseArray(code);
        List<Map<String, Object>> list = new ArrayList<>();
        for(int a=0;a<json.size();a++) {
            Map<String , Object> map = new HashMap<>();
            map.put("label",json.getJSONObject(a).getString("label"));
            map.put("value",json.getJSONObject(a).getString("value"));
            list.add(map);
        }
        ArrayList<String> res = new ArrayList<>();
        for(int i=0;i<list.size();i++) {
            res.add((String)list.get(i).get("label"));
        }
        return res;
    }

    public static Map<String, Object> getAnswers(String processData) {
        JSONObject jsonObject = JSONObject.parseObject(processData);
        Map maps = (Map)JSON.parse(processData);
        return maps;
    }

    public static void main(String[] args) {
        String processData = "{field101other: \"wfwafwa\", field102: \"选项一\", field102other: \"\", field101: \"其他\"}";

        ExpandUtil.getOptions("{\"options\": [{\"label\": \"选项一\", \"value\": 1}, {\"label\": \"选项二\", \"value\": 2}], \"prepand\": \"\", \"maxlength\": \"23\"}");
        Map<String, Object> answerMap = ExpandUtil.getAnswers(processData);
        for (Object map : answerMap.entrySet()){
            System.out.println(((Map.Entry)map).getKey()+"     " + ((Map.Entry)map).getValue());
            System.out.println(((Map.Entry)map).getKey().toString().length());
        }
    }
}