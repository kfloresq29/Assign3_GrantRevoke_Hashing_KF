package com.assign3.util;

import java.security.MessageDigest;

/**
 * Md5HashingClass 
 * Converts passwords to MD5 hash
 */
public class Md5HashingClass {

    /**
     * getMd5 - converts input string to MD5 hash
     * @param input - the password to hash
     * @return MD5 hash string (32 characters)
     */
    public String getMd5(String input) {
        try {
            // Create MD5 Hash
            MessageDigest digest = MessageDigest.getInstance("MD5");
            digest.update(input.getBytes());
            byte messageDigest[] = digest.digest();

            // Create Hex String
            StringBuffer hexString = new StringBuffer();
            for (int i = 0; i < messageDigest.length; i++) {
                String h = Integer.toHexString(0xFF & messageDigest[i]);
                while (h.length() < 2)
                    h = "0" + h;
                hexString.append(h);
            }
            return hexString.toString();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}
