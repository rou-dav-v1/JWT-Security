package my.cmp.jwt.filters;

import java.io.IOException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import my.cmp.jwt.dto.LogingRequest;
import my.cmp.jwt.util.JWTUtil;

public class JWTAuthenticationFilter extends OncePerRequestFilter{

	private final AuthenticationManager authenticationManager;
	private final JWTUtil jwtUtil;


	public JWTAuthenticationFilter(AuthenticationManager authenticationManager, JWTUtil jwtUtil) {
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if(!request.getServletPath().equals("/generate-token")) {
			filterChain.doFilter(request, response);
			return;
		}
		ObjectMapper mapper = new ObjectMapper();
		LogingRequest login = mapper.readValue(request.getInputStream(), LogingRequest.class);

		UsernamePasswordAuthenticationToken authToken = 
				new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword());

		Authentication authResult = authenticationManager.authenticate(authToken);

		if(authResult.isAuthenticated()) {
			String token = jwtUtil.generateToken(authResult.getName(), 15); //15 Min
			response.setHeader("Authorization", "Bearer"+ token);

			//set refresh token in httpOnly cookie
			String refreshToken = jwtUtil.generateToken(authResult.getName(), 7 * 24 * 60); // 7 days

			//we can also send it into the response body but then client has to store it in local storage or in-memory
			Cookie refreshCookie = new Cookie("refreshToken", refreshToken);
			refreshCookie.setHttpOnly(true);
			refreshCookie.setSecure(true); //set only over https
			refreshCookie.setPath("/generate-token");
			refreshCookie.setMaxAge(7*24*60*60); //7 days
			response.addCookie(refreshCookie);

		}
	}
}
