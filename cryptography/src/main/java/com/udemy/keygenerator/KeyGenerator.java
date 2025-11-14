package com.udemy.keygenerator;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.EncodedKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class KeyGenerator {

    private final File targetDir = new File("src/main/resources/keys");
    private final File publicKeyFile = new File(targetDir, "public.key");
    private final File privateKeyFile = new File(targetDir, "private.key");

    private final String algorithm = "RSA";
    private KeyPairGenerator keyGen;
    private final int keySize;
    private KeyFactory keyFactory;

    private PublicKey publicKey;
    private PrivateKey privateKey;
    
    public KeyGenerator() {
        this.keySize = 1024;
        initializeKeyGenerators();
    }

    public KeyGenerator(int keySize) {
        this.keySize = keySize;
        initializeKeyGenerators();
    }

    public KeyGenerator(String base64publicKey, String base64PrivateKey, int keySize) {
        this.keySize = keySize;
        initializeKeyGenerators();
        setBase64Keys(base64publicKey, base64PrivateKey);
    }

    public void instanciateKeys() {
        if (checkIfKeysExists()) {
            readKeys();
        } else {
            createKeysDirectory();
            generateKeyPair();
        }
    }

    private void setBase64Keys(String base64PublicKey, String base64PrivateKey) {
        try {
            byte[] publicKeyBytes = java.util.Base64.getDecoder().decode(base64PublicKey);
            EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(publicKeyBytes);
            setPublicKey(keyFactory.generatePublic(publicKeySpec));

            byte[] privateKeyBytes = java.util.Base64.getDecoder().decode(base64PrivateKey);
            EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
            setPrivateKey(keyFactory.generatePrivate(privateKeySpec));
        } catch (InvalidKeySpecException e) {
            System.out.println("Error decoding base64 keys: " + e.getMessage());
        }
    }

    private void initializeKeyPairGenerator() throws NoSuchAlgorithmException {
        keyGen = KeyPairGenerator.getInstance(this.algorithm);
        keyGen.initialize(keySize);
    }

    private boolean checkIfKeysExists() {
        return publicKeyFile.exists() && privateKeyFile.exists();
    }

    private void readKeys() {
        try {
            readPublicKey();
            readPrivateKey();
        } catch (IOException e) {
            System.out.println("Error reading keys: " + e.getMessage());
        } catch (InvalidKeySpecException e) {
            System.out.println("Error decoding key: " + e.getMessage());
        }
    }

    private void readPublicKey() throws IOException, InvalidKeySpecException {
        byte[] publicKeyBytes = Files.readAllBytes(publicKeyFile.toPath());
        EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(publicKeyBytes);
        setPublicKey(keyFactory.generatePublic(publicKeySpec));
    }

    private void readPrivateKey() throws IOException, InvalidKeySpecException {
        byte[] privateKeyBytes = Files.readAllBytes(privateKeyFile.toPath());
        EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
        setPrivateKey(keyFactory.generatePrivate(privateKeySpec));
    }

    private void createKeysDirectory() {
        if (!targetDir.exists()) {
            targetDir.mkdirs();
        }
    }

    private void generateKeyPair() {
        KeyPair keyPair = keyGen.generateKeyPair();
        savePublicKey(keyPair.getPublic());
        savePrivateKey(keyPair.getPrivate());
    }

    private void savePublicKey(PublicKey publicKey) {
        try (FileOutputStream fos = new FileOutputStream(publicKeyFile)) {
            fos.write(publicKey.getEncoded());
            setPublicKey(publicKey);
        } catch (Exception e) {
            System.out.println("Error saving public key: " + e.getMessage());
        }
    }

    private void savePrivateKey(PrivateKey privateKey) {
        try (FileOutputStream fos = new FileOutputStream(privateKeyFile)) {
            fos.write(privateKey.getEncoded());
            setPrivateKey(privateKey);
        } catch (Exception e) {
            System.out.println("Error saving private key: " + e.getMessage());
        }
    }

    private void initializeKeyGenerators() {
        try {
            initializeKeyPairGenerator();
            keyFactory = KeyFactory.getInstance(this.algorithm);
        } catch (NoSuchAlgorithmException e) {
            System.out.println("Error initializing key generators: " + e.getMessage());
        }
    }

    private void setPublicKey(PublicKey publicKey) {
        this.publicKey = publicKey;
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }

    public void printPublicKey() {
        System.out.println(java.util.Base64.getEncoder().encodeToString(publicKey.getEncoded()));
    }

    private void setPrivateKey(PrivateKey privateKey) {
        this.privateKey = privateKey;
    }

    public PrivateKey getPrivateKey() {
        return privateKey;
    }

    public void printPrivateKey() {
        System.out.println(java.util.Base64.getEncoder().encodeToString(privateKey.getEncoded()));
    }

}
