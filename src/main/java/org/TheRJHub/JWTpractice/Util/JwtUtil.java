package org.TheRJHub.JWTpractice.Util;

import java.security.Key;
import java.util.Date;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
@Component
public class JwtUtil {

    private static final String SECRET_KEY ="scretkeyscretkeyscretkeyscretkeyscretkeyscretkeyscretkey";

    private Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

//    public String generateToken(String name) {
//        return Jwts.builder()
//                .setSubject(name)
//                .signWith(key)
//                .compact();
//    }
    
    //setExptTime
    public String generateToken(String name) {
        return Jwts.builder()
                .setSubject(name)
                .signWith(key).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+1000*60+2))//2min
                .compact();
    }
    
    public String getUserName(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJwt(token).getBody().getSubject();
    }

    
    //validate the token
    public boolean isValidate(String token) {
    	Date date=Jwts.parserBuilder()
    			.setSigningKey(key)
    			.build()
    			.parseClaimsJwt(token).getBody().getExpiration();
   
    	return date.after(new Date())?true:false;
    }
    
    public boolean validate(String token,String name) {
    	String username = getUserName(token);
    	return username.equalsIgnoreCase(name) && isValidate(token);//builder design pattern: prototype n all
    }
    
}