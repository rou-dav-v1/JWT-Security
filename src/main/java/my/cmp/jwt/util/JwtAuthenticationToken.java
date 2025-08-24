package my.cmp.jwt.util;

import java.util.Collection;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import lombok.Data;

@Data
public class JwtAuthenticationToken extends AbstractAuthenticationToken {
	
	private final String token;

	public JwtAuthenticationToken(String token) {
		super(null);
		this.token = token;
		setAuthenticated(false);
	}
	
	  public String getToken() {
	        return token;
	    }

	    @Override
	    public Object getCredentials() {
	        return token;
	    }

	    @Override
	    public Object getPrincipal() {
	        return null;
	    }
}
