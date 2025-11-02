package com.abm.mainet.common.utility;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.exception.FrameworkException;

/**
 * @author Ritesh.Patil Used for text encryption decryption
 *
 */
public class EncryptionAndDecryption {

    static Logger logger = org.slf4j.LoggerFactory.getLogger(EncryptionAndDecryption.class);

    public static void main(final String[] args) throws IllegalBlockSizeException {
        final String name = "Ritesh.Patil";
        EncryptionAndDecryption.encrypt(name);
    }

    private static final byte[] key = "KNOWLEDGEABMWARE".getBytes(StandardCharsets.UTF_8);
    private static byte[]  authKey= "GCMNOPADDING".getBytes();
    
    
    public static String encrypt(final String strToEncrypt) throws IllegalBlockSizeException {
        try {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        SecretKeySpec secretKey = new SecretKeySpec(key, MainetConstants.AES);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        byte[] encryptedBytes = cipher.doFinal(strToEncrypt.getBytes(StandardCharsets.UTF_8));
        return java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(encryptedBytes); // URL-safe
    } catch (final IllegalBlockSizeException e) {
        throw e;
    } catch (final Exception e) {
        throw new FrameworkException(e);
    }
    }

    public static String decrypt(final String strToDecrypt) throws IllegalBlockSizeException {
    	try {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        SecretKeySpec secretKey = new SecretKeySpec(key, MainetConstants.AES);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);

        byte[] decodedBytes = java.util.Base64.getUrlDecoder().decode(strToDecrypt); // URL-safe
        byte[] decryptedBytes = cipher.doFinal(decodedBytes);

        return new String(decryptedBytes, StandardCharsets.UTF_8);
        
    } catch (final IllegalBlockSizeException e) {
        throw e;
    } catch (final Exception e) {
        throw new FrameworkException(e);
    }
    }

   /* public static String encrypt(final String strToEncrypt) throws IllegalBlockSizeException {
        try {
            final Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            final SecretKeySpec secretKey = new SecretKeySpec(key, MainetConstants.AES);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            final String encryptedString = Base64.encodeBase64URLSafeString(cipher.doFinal(strToEncrypt.getBytes()));
            return encryptedString;
        } catch (final IllegalBlockSizeException e) {
            throw e;
        } catch (final Exception e) {
            throw new FrameworkException(e);
        }

    }

    public static String decrypt(final String strToDecrypt) throws IllegalBlockSizeException {
        try {

            final Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            final SecretKeySpec secretKey = new SecretKeySpec(key, MainetConstants.AES);
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            final String decryptedString = new String(cipher.doFinal(Base64.decodeBase64(strToDecrypt)));
            return decryptedString;
        } catch (final IllegalBlockSizeException e) {
            throw e;
        } catch (final Exception e) {
            throw new FrameworkException(e);
        }
    }
*/
public static String encrypt(String input, String key)
	{
    	byte[] crypted = null;
  	  try{
  	    SecretKeySpec skey = new SecretKeySpec(key.getBytes(), MainetConstants.AES);
  	      Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
  	      cipher.init(Cipher.ENCRYPT_MODE, skey);
  	      crypted = cipher.doFinal(input.getBytes());
  	    }catch(Exception e){
  	    	logger.error("Unable to encrypt");
  	    }
  	    return new String(Base64.encodeBase64(crypted));
	}

    public static String decrypt(String input, String key){
    	
    	 byte[] output = null;
 	    try{
 	      SecretKeySpec skey = new SecretKeySpec(key.getBytes(), MainetConstants.AES);
 	      Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
 	      cipher.init(Cipher.DECRYPT_MODE, skey);
 	      output = cipher.doFinal(Base64.decodeBase64(input));
 	    }catch(Exception e){
 	    	logger.error("Unable to decrypt");
 	    }
 	    return new String(output);
 	}
 	
    public static String checkSum(String input) throws NoSuchAlgorithmException
	{

        MessageDigest md = MessageDigest.getInstance("SHA_256");
        md.update(input.getBytes());
 
        byte byteData[] = md.digest();
        StringBuffer hexString = new StringBuffer();
    	for (int i=0;i<byteData.length;i++) {
    		String hex=Integer.toHexString(0xff & byteData[i]);
   	     	if(hex.length()==1) hexString.append('0');
   	     	hexString.append(hex);
    	}
    	return  hexString.toString();
	}
    
    public static String encryptPOSKey(String input, String secretKey) {
        String str = "";
        try {
            String hmacAlgo = "HmacSHA256";
            javax.crypto.spec.SecretKeySpec key = new javax.crypto.spec.SecretKeySpec((secretKey).getBytes("UTF-8"), hmacAlgo);
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance(hmacAlgo);
            mac.init(key);
            byte[] hashInBytes = mac.doFinal(input.getBytes("UTF-8"));

            String digest = java.util.Base64.getUrlEncoder().encodeToString(hashInBytes);
            System.out.println("digest:" + digest);
            return digest;
        } catch (Exception e) {
        }
        return str;
    }
    
    public static String encryptUsingGCMPadding(String input) throws Exception {
       // byte[] keyBytes = new byte[16]; // 128-bit key
        //SecureRandom random = new SecureRandom();
        //random.nextBytes(keyBytes);
        SecretKey secretKey = new SecretKeySpec(key, MainetConstants.AES);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

        //byte[] iv = new byte[12]; // 96 bits IV
        //random.nextBytes(iv);
        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, authKey); // 128-bit authentication tag length
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmSpec);
        byte[] ciphertext = cipher.doFinal(input.getBytes());
        byte[] authenticationTag = cipher.getParameters().getParameterSpec(GCMParameterSpec.class).getIV();
        return new String(Base64.encodeBase64(ciphertext));
       

       
    }
    
    public static String decryptUsingGCMPadding(String input) throws Exception {
        SecretKey secretKey = new SecretKeySpec(key, MainetConstants.AES);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, authKey);        
        cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmSpec);
        byte[] output = cipher.doFinal(Base64.decodeBase64(input));        
       return new String(output);
    }
}
