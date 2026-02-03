/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Util;

import java.security.MessageDigest;

/**
 *
 * @author Administrator
 */
public class Sha256Generator {
    String encryptedString = "";

    // Get the encrypted String
    public String getSha256String() {
        return encryptedString;
    }
    // Set the string for encryption

    public void setSha256String(String str) {
        sha256Encryptor(str);
    }

    //this method generates the sha1 code
    private void sha256Encryptor(String str) {
        try {
            MessageDigest mdb = MessageDigest.getInstance("SHA-256");
            StringBuilder sb = new StringBuilder();
            byte[] msg1 = str.getBytes("UTF-8");
            mdb.update(msg1);
            byte[] aMessageDigest = mdb.digest();
            String hex = null;
            for (int i = 0; i < aMessageDigest.length; i++) {
                hex = Integer.toHexString(0xFF & aMessageDigest[i]);
                if (hex.length() < 2) {
                    sb.append("0");
                }
                sb.append(hex);
            }
            encryptedString = sb.toString();
        } catch (Exception e) {
            System.out.println("Some Error Occured while finding the messagedigest");
        }
    }//sha1Encryptor method ends here
}
