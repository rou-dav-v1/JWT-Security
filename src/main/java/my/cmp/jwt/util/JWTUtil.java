package my.cmp.jwt.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

	private static final String SECRET_KEY = "your-secure-secret-key-min-32byte";
	private static final  Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

	//Generate JWT token
	public String generateToken(String username, long expiryMinutex) {
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expiryMinutex * 60 * 1000))
				.signWith(key,SignatureAlgorithm.HS256)
				.compact();
	}

	public String validateAndExtractUserName(String token) {
		try {
			return Jwts.parser()
					.setSigningKey(key)
					.parseClaimsJws(token)
					.getBody()
					.getSubject();
		}catch(JwtException e) {
			return e.getMessage();
		}
	}
}
