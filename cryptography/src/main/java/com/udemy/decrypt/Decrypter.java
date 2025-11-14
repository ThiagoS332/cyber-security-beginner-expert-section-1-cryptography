package com.udemy.decrypt;

import java.nio.charset.StandardCharsets;
import java.security.PrivateKey;

import javax.crypto.Cipher;

public class Decrypter {

    private final String algorithm;
    private Cipher cipher;

    private final PrivateKey privateKey;

    public Decrypter(PrivateKey privateKey) {
        this.algorithm = "RSA";
        this.privateKey = privateKey;
        initializeCipher();
    }

    public Decrypter(String algorithm, PrivateKey privateKey) {
        this.algorithm = algorithm;
        this.privateKey = privateKey;
        initializeCipher();
    }

    private void initializeCipher() {
        try {
            cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.DECRYPT_MODE, privateKey);
        } catch (Exception e) {
            System.out.println("Error initializing decrypter cipher: " + e.getMessage());
        }
    }

    public String decryptMessage(byte[] encryptedMessage) {
        byte[] decryptedMessageBytes;
        String decryptedMessage = null;
        try {
            decryptedMessageBytes = cipher.doFinal(encryptedMessage);
            decryptedMessage = new String(decryptedMessageBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            System.out.println("Error decrypting message: " + e.getMessage());
        }
        return decryptedMessage;
    }

    public String decryptMessage(String encryptedMessage) {
        byte[] encryptedMessageBytes = encryptedMessage.getBytes(StandardCharsets.UTF_8);
        byte[] decryptedMessageBytes;
        String decryptedMessage = null;
        try {
            decryptedMessageBytes = cipher.doFinal(encryptedMessageBytes);
            decryptedMessage = new String(decryptedMessageBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            System.out.println("Error decrypting message: " + e.getMessage());
        }
        return decryptedMessage;
    }


}