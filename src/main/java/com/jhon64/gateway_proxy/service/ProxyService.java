package com.jhon64.gateway_proxy.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jhon64.gateway_proxy.dto.EncryptedRequestDTO;
import com.jhon64.gateway_proxy.dto.ProxyRequestDTO;
import com.jhon64.gateway_proxy.security.AESService;
import com.jhon64.gateway_proxy.security.RSAService;

import tools.jackson.databind.ObjectMapper;

@Service
public class ProxyService {

    private final RSAService rsaService;
    private final AESService aesService;
    private final ForwardService forwardService;
    private final ObjectMapper mapper;

    public ProxyService(RSAService rsaService,
            AESService aesService,
            ForwardService forwardService,
            ObjectMapper mapper) {
        this.rsaService = rsaService;
        this.aesService = aesService;
        this.forwardService = forwardService;
        this.mapper = mapper;
    }

    public ResponseEntity<?> handle(EncryptedRequestDTO encrypted) throws Exception {

        // 1️⃣ Desencriptar AES Key
        String aesKey = rsaService.decrypt(encrypted.getEncryptedKey());

        // 2️⃣ Desencriptar payload
        String json = aesService.decrypt(encrypted.getEncryptedData(), aesKey);

        ProxyRequestDTO request = mapper.readValue(json, ProxyRequestDTO.class);

        // 3️⃣ Reenviar al backend destino
        return forwardService.forward(request);
    }
}
