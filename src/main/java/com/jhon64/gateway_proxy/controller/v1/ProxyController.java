package com.jhon64.gateway_proxy.controller.v1;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jhon64.gateway_proxy.dto.EncryptedRequestDTO;
import com.jhon64.gateway_proxy.service.ProxyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/v1/proxy")
@Tag(name = "Gateway Proxy", description = "Reenvío seguro de peticiones cifradas")
public class ProxyController {

    private final ProxyService proxyService;

    public ProxyController( ProxyService proxyService) {
        this.proxyService = proxyService;
    }

     @Operation(
        summary = "Proxy cifrado",
        description = "Recibe una petición cifrada, la desencripta y la reenvía al backend correspondiente"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Petición procesada correctamente"),
        @ApiResponse(responseCode = "400", description = "Petición inválida"),
        @ApiResponse(responseCode = "401", description = "No autorizado"),
        @ApiResponse(responseCode = "500", description = "Error interno")
    })
    @PostMapping
    public ResponseEntity<?> proxy(@RequestBody EncryptedRequestDTO request) throws Exception {
        return proxyService.handle(request);
    }
}
