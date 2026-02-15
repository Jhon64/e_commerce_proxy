package com.jhon64.gateway_proxy.dto;

import java.util.Map;

public class ProxyRequestDTO {
    private String url; // /logs | /stream/start
    private String httpMethod; // GET | POST | PUT | DELETE
    private Object body; // cualquier payload
    private Map<String, String> headers;

    public String getUrl() {
        return url;
    }

    public String getHttpMethod() {
        return httpMethod;
    }

    public Object getBody() {
        return body;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }
}