package com.udemy.encrypt;

import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.util.Base64;

import javax.crypto.Cipher;

public class Encrypter {

    private final String algorithm;
    private Cipher cipher;

    private final PublicKey publicKey;

    public Encrypter(PublicKey publicKey) {
        this.algorithm = "RSA";
        this.publicKey = publicKey;
        initializeCipher();
    }

    public Encrypter(String algorithm, PublicKey publicKey) {
        this.algorithm = algorithm;
        this.publicKey = publicKey;
        initializeCipher();
    }

    private void initializeCipher() {
        try {
            cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        } catch (Exception e) {
            System.out.println("Error initializing encrypter cipher: " + e.getMessage());
        }
    }

    public byte[] encryptMessage(String message) {
        byte[] encryptedMessage = null;
        try {
            encryptedMessage = cipher.doFinal(message.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            System.out.println("Error encrypting message: " + e.getMessage());
        }
        return encryptedMessage;
    }

    public String convertEncryptedMessageToString(byte[] encryptedMessageBytes) {
        return Base64.getEncoder().encodeToString(encryptedMessageBytes);
    }

}