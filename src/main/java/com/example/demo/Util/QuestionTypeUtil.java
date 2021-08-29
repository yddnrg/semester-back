package com.example.demo.Util;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;

public class QuestionTypeUtil {
    public Map<String, String> transType = new HashMap<>();
    public void setTransType(Map<String, String> transType) {
        transType.put("INPUT", "单行文本");
        transType.put("TEXTAREA","多行文本");
        transType.put("SELECT","下拉选择");
        transType.put("RADIO", "单选");
        transType.put("CHECKBOX", "多选");
        transType.put("RATE","评分");
        transType.put("INPUT_MAP","定位");
        this.transType = transType;
    }
}
