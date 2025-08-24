package my.cmp.jwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import my.cmp.jwt.entity.UserRegisterEntity;
import my.cmp.jwt.repository.UserRegisterEntityRepository;

@Service
public class UserRegisterEntityService implements UserDetailsService{

	@Autowired
	UserRegisterEntityRepository userAuthEntityRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 UserRegisterEntity userDetails = userAuthEntityRepo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("User Not Found!"));
		 return userDetails;
	}
	
	public UserDetails save(UserRegisterEntity userRegisterEntity) {
		 UserRegisterEntity saving = userAuthEntityRepo.save(userRegisterEntity);
		 return saving;
	}
}
