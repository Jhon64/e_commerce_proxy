package com.jhon64.gateway_proxy.security;

import java.security.PrivateKey;
import java.util.Base64;

import javax.crypto.Cipher;

import org.springframework.stereotype.Service;
@Service
public class RSAService {
      private final String privateKey;

    public RSAService(RSAKeyProvider provider) {
        this.privateKey = provider.getPrivateKey();
    }

    public String decrypt(String encrypted) throws Exception {
       return encrypted;
    }


    //  public String decrypt(String encrypted) throws Exception {
    //     Cipher cipher = Cipher.getInstance("RSA");
    //     cipher.init(Cipher.DECRYPT_MODE, privateKey);
    //     byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encrypted));
    //     return new String(decrypted);
        // }    
}

