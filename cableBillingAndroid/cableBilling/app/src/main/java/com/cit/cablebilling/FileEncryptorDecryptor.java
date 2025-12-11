package com.cit.cablebilling;

import javax.crypto.*;
import javax.crypto.spec.*;
import java.io.*;
public class FileEncryptorDecryptor {

    /*public static void main(String[] args) {
        String inputFile = "D:\\packageupload.txt";
        String encryptedFile = "D:\\encryptedfile.txt";
        String decryptedFile = "D:\\testdecry.txt";

        byte[] key = "TefBk39Ckby3vK38".getBytes(); // Convert key to bytes using UTF-8
        byte[] iv = "!QAZ2WSX#EDC4RFV".getBytes(); // Convert IV to bytes using UTF-8

        System.out.println("Generated Key: " + new String(key));
        System.out.println("Generated IV: " + new String(iv));

        encryptFile(inputFile, encryptedFile, key, iv);
        decryptFile(encryptedFile, decryptedFile, key, iv);

        System.out.println("Encryption and decryption completed successfully.");
    }*/

    public static void encryptFile(String inputFile, String outputFile, byte[] key, byte[] iv) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            SecretKeySpec secretKey = new SecretKeySpec(key, "AES");
            IvParameterSpec ivSpec = new IvParameterSpec(iv);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);

            processFile(cipher, inputFile, outputFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void decryptFile(String inputFile, String outputFile, byte[] key, byte[] iv) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            SecretKeySpec secretKey = new SecretKeySpec(key, "AES");
            IvParameterSpec ivSpec = new IvParameterSpec(iv);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);

            processFile(cipher, inputFile, outputFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void processFile(Cipher cipher, String inputFile, String outputFile) throws IOException {
        try (
                FileInputStream inputStream = new FileInputStream(inputFile);
                FileOutputStream outputStream = new FileOutputStream(outputFile);
                CipherInputStream cipherInputStream = new CipherInputStream(inputStream, cipher)
        ) {
            byte[] buffer = new byte[inputFile.length()];
            int bytesRead;

            while ((bytesRead = cipherInputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
    }
}