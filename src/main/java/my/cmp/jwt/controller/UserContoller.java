package my.cmp.jwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import my.cmp.jwt.entity.UserRegisterEntity;
import my.cmp.jwt.service.UserRegisterEntityService;

@RestController
@RequestMapping("/v1")
public class UserContoller {

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UserRegisterEntityService entityService;

	/*
	  This API is use to register the user into the system. username, password, role.
	 */
	@PostMapping("/user-register")
	public ResponseEntity<String> register(@RequestBody UserRegisterEntity userRegisterDetails){

		//Hashing the password before saving into db
		userRegisterDetails.setPassword(passwordEncoder.encode(userRegisterDetails.getPassword()));

		entityService.save(userRegisterDetails);

		return ResponseEntity.ok("User Register Successully!!");    		
	}

	@GetMapping("/fetch-users")
	public Object getUserDetails() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		//              String name = authentication.getName();
		//              Object credentials = authentication.getCredentials();
		return authentication;
	}
}
