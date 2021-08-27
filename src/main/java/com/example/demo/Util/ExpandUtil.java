package com.example.demo.Util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
<<<<<<< HEAD
=======
import com.sun.corba.se.spi.ior.ObjectKey;
import org.apache.tomcat.util.buf.StringUtils;
import org.springframework.data.relational.core.sql.In;
>>>>>>> ccba586fe0b7ec656c9349cd2adea5d1f74c6770

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpandUtil {


    public static ArrayList<Map<String, Object>> getOptions(String expand) {
//        boolean type = (question.getQuestionType().equals("RADIO"))
//                ||(question.getQuestionType().equals("CHECKBOX"))||(question.getQuestionType().equals("SELECT"));
//        if(!type) {
//            return null;
//        }
        System.out.println("-------getOptions--" + expand);
        JSONObject jsonObject = JSONObject.parseObject(expand);
        String code = jsonObject.getString("options");
        System.out.println(code);
        JSONArray json = JSONArray.parseArray(code);
        ArrayList<Map<String, Object>> list = new ArrayList<>();
        for(int a=0;a<json.size();a++) {
            Map<String , Object> map = new HashMap<>();
            map.put("label",json.getJSONObject(a).getString("label"));
            map.put("value",json.getJSONObject(a).getString("value"));
            if(json.getJSONObject(a).getString("rest")!=null) {
                map.put("rest",Integer.parseInt(json.getJSONObject(a).getString("rest")));
                map.put("tot",Integer.parseInt(json.getJSONObject(a).getString("tot")));
            }
            list.add(map);
        }
        for(Map<String, Object> tem : list)  {
            System.out.println(tem.get("label")+"   "+tem.get("value")+"    "+tem.get("rest")+"     "+tem.get("tot"));
//            System.out.println((tem.get("tot") instanceof String));
        }
        System.out.println("-----getOptions-----");
        return list;
    }

    public static String updateRest(ArrayList<Map<String, Object>> temxData, int index) {
        String expand = "";
        for(int i=0;i<temxData.size();i++) {
            if(i == index) {
                int original = Integer.parseInt(temxData.get(i).get("rest").toString()) - 1;
                temxData.get(i).put("rest", original);
                break;
            }
        }
        List<String> temporary = new ArrayList<>();
        for(Map<String, Object> tem : temxData) {
            String jsonString = JSON.toJSONString(tem);
            System.out.println(jsonString);
            temporary.add(jsonString);
        }
        expand = StringUtils.join(temporary, ',');
        System.out.println(expand);
        String res = "{\"options\":["+expand+"]}";
        System.out.println("-----updateRest-----");
        return res;
    }

    public static Map<String, Object> getAnswers(String processData) {
        JSONObject jsonObject = JSONObject.parseObject(processData);
        Map maps = (Map)JSON.parse(processData);
        return maps;
    }

    public static void main(String[] args) {
        String processData = "{field101other: \"wfwafwa\", field102: \"选项一\", field102other: \"\", field101: \"其他\"}";

//        ExpandUtil.getOptions("{\"options\": [{\"label\": \"选项一\", \"value\": 1}, {\"label\": \"选项二\", \"value\": 2}], \"prepand\": \"\", \"maxlength\": \"23\"}");
        ArrayList<Map<String , Object>> temp = ExpandUtil.getOptions("{\"optionType\":\"default\",\"border\":false,\"options\":[{\"label\":\"选项一\",\"value\":1,\"rest\":30,\"tot\":40},{\"label\":\"选项二\",\"value\":2,\"rest\":30,\"tot\":30}],\"size\":\"medium\"}");
        Map<String, Object> answerMap = ExpandUtil.getAnswers(processData);
        ExpandUtil.updateRest(temp, 1);
//        for (Object map : answerMap.entrySet()){
//            System.out.println(((Map.Entry)map).getKey()+"     " + ((Map.Entry)map).getValue());
//            System.out.println(((Map.Entry)map).getKey().toString().length());
//        }
    }
}

//{"rest":29,"tot":40,"label":"选项一","value":"1"},{"rest":29,"tot":30,"label":"选项二","value":"2"}
//{"optionType":"default","border":false,"options":[{"label":"选项一","value":1,"rest":30,"tot":40},{"label":"选项二","value":2,"rest":30,"tot":30}],"size":"medium"}]