package com.adix.ShuttleBooking.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Service
public class JwtService{

    public String generateToken(String firstName){
        Map<String,Object> claims=new HashMap<>();

        return Jwts.builder()
                .setClaims(claims)
                //.addClaims()
                .setSubject(firstName)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+60*60*30))
                .signWith(getKey())
                .compact();

    }

    String secretKey;
    public JwtService(){
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
            SecretKey sk = keyGen.generateKey();
            secretKey = Base64.getEncoder().encodeToString(sk.getEncoded());
        }catch(Exception e){
            throw new RuntimeException(e);
        }

    }

    private Key getKey(){
        byte[] keyBytes =Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

}




//
//@Service
//public class JwtService {
//    public String generateToken(String firstName) {
//        Map<String,Object> claims=new HashMap<>();
//        return Jwts.builder().setClaims(claims)
//                .setSubject(firstName)
//                .setIssuedAt(new Date(System.currentTimeMillis()))
//                .setExpiration(new Date(System.currentTimeMillis()+180000000))
//                .signWith(getKey(), SignatureAlgorithm.HS256).compact();
//    }
//    String secretKey;
//    public JwtService(){
//        this.secretKey=getSecretKey();
//    }
//
//    private String getSecretKey(){
//        try{
//            KeyGenerator key=KeyGenerator.getInstance("HmacSHA256");
//            SecretKey secret=key.generateKey();
//            return Base64.getEncoder().encodeToString(secret.getEncoded());
//        }
//        catch(Exception e){
//            throw new RuntimeException("Error generating key");
//        }
//    }
//
//    private Key getKey() {
//
//        byte b[] = Decoders.BASE64.decode(secretKey);
//        return Keys.hmacShaKeyFor(b);
//    }
//}
