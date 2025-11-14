package com.udemy;

import com.udemy.decrypt.Decrypter;
import com.udemy.encrypt.Encrypter;
import com.udemy.keygenerator.KeyGenerator;

public class Main {
    public static void main(String[] args) {
        String secretMessage = "This is a confidential sentence that needs to be encrypted";

        KeyGenerator keyGenerator = new KeyGenerator();
        keyGenerator.instanciateKeys();

        Encrypter encrypter = new Encrypter(keyGenerator.getPublicKey());
        byte[] encryptedMessage = encrypter.encryptMessage(secretMessage);
        System.out.println("Encrypted Message: " + encrypter.convertEncryptedMessageToString(encryptedMessage));

        Decrypter decrypter = new Decrypter(keyGenerator.getPrivateKey());
        String decryptedMessage = decrypter.decryptMessage(encryptedMessage);
        System.out.println("Decrypted Message: " + decryptedMessage);
    }
}