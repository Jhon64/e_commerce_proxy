package com.jhon64.gateway_proxy.service;



import com.jhon64.gateway_proxy.dto.ProxyRequestDTO;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.Set;

@Service
public class ForwardService {

    private final RestTemplate restTemplate;

    // 🔐 Rutas permitidas (whitelist)
    private static final Map<String, String> ROUTE_MAP = Map.of(
            "/logs",   "http://nest-logs-service",
            "/stream", "http://go-stream-service"
    );

    private static final Set<String> ALLOWED_METHODS =
            Set.of("GET", "POST", "PUT", "DELETE");

    public ForwardService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ResponseEntity<?> forward(ProxyRequestDTO request) {

        validateRequest(request);

        String baseUrl = resolveBaseUrl(request.getUrl());

        HttpHeaders headers = new HttpHeaders();

        // Propagar headers
        if (request.getHeaders() != null) {
            request.getHeaders().forEach(headers::add);
        }

        HttpEntity<Object> entity =
                new HttpEntity<>(request.getBody(), headers);

        try {
            return restTemplate.exchange(
                    baseUrl + request.getUrl(),
                    HttpMethod.valueOf(request.getHttpMethod()),
                    entity,
                    Object.class
            );

        } catch (Exception ex) {
            throw new RuntimeException("Error reenviando request al backend", ex);
        }
    }

    // ===============================
    // 🔐 VALIDACIONES
    // ===============================
    private void validateRequest(ProxyRequestDTO request) {

        if (request.getUrl() == null || request.getUrl().isBlank()) {
            throw new SecurityException("URL requerida");
        }

        if (!ALLOWED_METHODS.contains(request.getHttpMethod())) {
            throw new SecurityException("Método HTTP no permitido");
        }
    }

    private String resolveBaseUrl(String url) {

        return ROUTE_MAP.entrySet().stream()
                .filter(e -> url.startsWith(e.getKey()))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow(() ->
                        new SecurityException("Ruta no autorizada: " + url)
                );
    }
}
