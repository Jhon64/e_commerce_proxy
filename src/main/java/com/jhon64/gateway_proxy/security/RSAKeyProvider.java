package com.jhon64.gateway_proxy.security;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class RSAKeyProvider {

    private final String privateKey;
    private final String publicKey;

    public RSAKeyProvider() throws Exception {
        // this.privateKey = loadPrivateKey("keys/private_key.pem");
        // this.publicKey = loadPublicKey("keys/public_key.pem");
        this.publicKey = UUID.randomUUID().toString();
        this.privateKey = UUID.randomUUID().toString();

    }

    public String getPrivateKey() {
        return privateKey;
    }

    public String getPublicKey() {
        return publicKey;
    }

    // =========================
    // ===== PRIVATE KEY =======
    // =========================
    private PrivateKey loadPrivateKey(String path) throws Exception {

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream(path);

        String key = new String(is.readAllBytes(), StandardCharsets.UTF_8)
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");

        byte[] decoded = Base64.getDecoder().decode(key);

        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePrivate(spec);
    }

    // =========================
    // ===== PUBLIC KEY ========
    // =========================
    private PublicKey loadPublicKey(String path) throws Exception {

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream(path);

        String key = new String(is.readAllBytes(), StandardCharsets.UTF_8)
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");

        byte[] decoded = Base64.getDecoder().decode(key);

        X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePublic(spec);
    }
}
