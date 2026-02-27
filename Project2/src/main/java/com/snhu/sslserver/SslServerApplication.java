// Programmer: Travis Erwin
// Date: Feb 21, 2026
// Project 2
// Course: CS-305
// Instructor: Kevin Caramancion

package com.snhu.sslserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@SpringBootApplication
public class SslServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SslServerApplication.class, args);
	}

}

@RestController
class ServerController{
    // endpoint to demonstrate SHA-256 hashing
    @RequestMapping("/hash")
    public String myHash() throws NoSuchAlgorithmException {
    	String data = "Travis Erwin - Hello World Check Sum!";
    	MessageDigest msgDigest = MessageDigest.getInstance("SHA-256");
    	byte[] byteArr = msgDigest.digest(data.getBytes(StandardCharsets.UTF_8));
    	String checksum = bytesToHex(byteArr);
    	
        return "<p>data: "+data+"</p>"+
			   "<p>Name of Cipher Algorithm Used : SHA-256 : checksum: "+ checksum +"</p>";
    }
   
    // method to convert byte array to hex string
    private static String bytesToHex(byte[] hash) {
    	StringBuilder hexString = new StringBuilder();
    	for (byte b : hash) {
    		String hex = Integer.toHexString(0xff & b);
    		if(hex.length() == 1) {
    			hexString.append('0');
    		}
    		hexString.append(hex);
    	
    	}
    	return hexString.toString();
	
    }
}