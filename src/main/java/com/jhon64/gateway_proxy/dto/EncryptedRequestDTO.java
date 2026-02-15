package com.jhon64.gateway_proxy.dto;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Petición cifrada enviada desde el frontend")
public class EncryptedRequestDTO {

    @Schema(description = "URL destino del backend", example = "/api/users")
    public String url;

    @Schema(description = "Método HTTP", example = "POST")
    public String httpMethod;

    @Schema(description = "Body cifrado en AES", example = "U2FsdGVkX1...")
    public String body;

    @Schema(description = "Headers adicionales")
    public Map<String, String> httpOptions;

    private String encryptedData; // payload AES cifrado
    private String encryptedKey; // clave AES cifrada con RSA

    public String getEncryptedKey() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEncryptedKey'");
    }

    public String getEncryptedData() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEncryptedKey'");
    }
}
