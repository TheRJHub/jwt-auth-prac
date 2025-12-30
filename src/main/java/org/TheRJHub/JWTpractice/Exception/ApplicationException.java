package org.TheRJHub.JWTpractice.Exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import io.jsonwebtoken.ExpiredJwtException;

@RestControllerAdvice
public class ApplicationException {
	@ExceptionHandler(ExpiredJwtException.class)
	public String jwtException(ExpiredJwtException e) {
		return "Token has expired";
	}
}
