package org.TheRJHub.JWTpractice.Controller;

import org.TheRJHub.JWTpractice.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JwtController {
	@Autowired
	private JwtUtil jwt;
	
    @PostMapping("/login/{username}")
    public String generate(@PathVariable String username) {
        return jwt.generateToken(username);
    }
    
    @GetMapping("/get")
    public String get(@RequestHeader("Authorization") String token) {
        return jwt.getUserName(token);
    }
    
    @GetMapping("/validate")
    public boolean validateToken(@RequestParam String token) {
        return jwt.isValidate(token);
    }
    @GetMapping("/check/{name}")
    public boolean validateTokenCheck(@RequestHeader("Authorization") String token,@PathVariable String name) {
        return jwt.validate(token,name);
    }

    
    
}
