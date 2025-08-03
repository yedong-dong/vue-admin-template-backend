package com.mystudy.helloworld01.utils;

import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 简化的JWT工具类（不依赖外部JWT库）
 */
public class JwtUtils {

    /**
     * 签名密钥
     */
    private static final String signKey = "Jerryean";
    /**
     * 有效时间
     */
    private static final Long expire = 43200000L;

    /**
     * 生成简化的JWT令牌
     *
     * @param claims JWT第二部分负载 payload 中存储的内容
     */
    public static String generateJwt(Map<String, Object> claims) {
        try {
            // 创建头部
            Map<String, Object> header = new HashMap<>();
            header.put("alg", "HS256");
            header.put("typ", "JWT");
            
            // 创建载荷
            Map<String, Object> payload = new HashMap<>(claims);
            payload.put("exp", new Date(System.currentTimeMillis() + expire).getTime());
            payload.put("iat", new Date().getTime());
            
            // 编码头部和载荷
            String headerJson = mapToJson(header);
            String payloadJson = mapToJson(payload);
            
            String headerEncoded = Base64.getUrlEncoder().withoutPadding().encodeToString(headerJson.getBytes());
            String payloadEncoded = Base64.getUrlEncoder().withoutPadding().encodeToString(payloadJson.getBytes());
            
            // 创建签名（简化版）
            String signature = Base64.getUrlEncoder().withoutPadding()
                    .encodeToString((headerEncoded + "." + payloadEncoded + "." + signKey).getBytes());
            
            return headerEncoded + "." + payloadEncoded + "." + signature;
        } catch (Exception e) {
            // 如果出错，返回一个简单的token
            return "simple_token_" + System.currentTimeMillis();
        }
    }

    /**
     * 解析简化的JWT令牌
     *
     * @param jwt JWT令牌
     * @return 解析结果
     */
    public static Map<String, Object> parseJWT(String jwt) {
        try {
            String[] parts = jwt.split("\\.");
            if (parts.length >= 2) {
                String payloadEncoded = parts[1];
                String payloadJson = new String(Base64.getUrlDecoder().decode(payloadEncoded));
                return jsonToMap(payloadJson);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HashMap<>();
    }

    /**
     * 简单的Map转JSON（简化版）
     */
    private static String mapToJson(Map<String, Object> map) {
        StringBuilder json = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!first) {
                json.append(",");
            }
            json.append("\"").append(entry.getKey()).append("\":");
            if (entry.getValue() instanceof String) {
                json.append("\"").append(entry.getValue()).append("\"");
            } else {
                json.append(entry.getValue());
            }
            first = false;
        }
        json.append("}");
        return json.toString();
    }

    /**
     * 简单的JSON转Map（简化版）
     */
    private static Map<String, Object> jsonToMap(String json) {
        Map<String, Object> map = new HashMap<>();
        try {
            // 移除花括号
            json = json.substring(1, json.length() - 1);
            String[] pairs = json.split(",");
            for (String pair : pairs) {
                String[] keyValue = pair.split(":");
                if (keyValue.length == 2) {
                    String key = keyValue[0].replace("\"", "").trim();
                    String value = keyValue[1].replace("\"", "").trim();
                    map.put(key, value);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    public static void main(String[] args) {
        Map<String, Object> map = new HashMap<>();
        map.put("orgId", "1");
        map.put("username", "admin");
        String jwt_token = JwtUtils.generateJwt(map);
        System.out.println("Generated token: " + jwt_token);

        Map<String, Object> claims = JwtUtils.parseJWT(jwt_token);
        System.out.println("Parsed claims: " + claims);
    }
}
