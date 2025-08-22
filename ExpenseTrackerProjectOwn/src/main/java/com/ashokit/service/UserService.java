package com.ashokit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ashokit.entity.User;
import com.ashokit.repo.UserRepository;

@Service
public class UserService implements UserDetailsService{
	
	  @Autowired
	  private UserRepository userRepo;
	  
	  @Override
	  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		    User user = userRepo.findByUsername(username)
		    		     .orElseThrow(() -> new UsernameNotFoundException("User not found"));
		    
		    return org.springframework.security.core.userdetails.User
		    		  .withUsername(user.getUsername())
		    		  .password(user.getPassword())
		    		  .authorities("USER")
		    		  .build();
	  }
	  
	  public User getCurrentUser() {
		  Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		  String username = auth.getName();
		  return userRepo.findByUsername(username).orElseThrow();
	  }

}
