package com.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.config.JwtUtil;
import com.ashokit.dtos.AuthRequest;
import com.ashokit.dtos.AuthResponse;
import com.ashokit.entity.User;
import com.ashokit.repo.UserRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired 
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@PostMapping("/register")
	public String register(@RequestBody AuthRequest request) {
		User user = new User();
		user.setUsername(request.getUsername());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		userRepo.save(user);
		
		return "User registered Successfully";
		
	}
	
	@PostMapping("/login")
	public AuthResponse login(@RequestBody AuthRequest request) {
		User user = userRepo.findByUsername(request.getUsername())
				.orElseThrow(()->new RuntimeException("User not found"));
		 if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			 throw new RuntimeException("Invalid credentials");
		 }
		 String token = jwtUtil.generateToken(user.getUsername());
		 return new AuthResponse(token);
		 
		
	}
	

}
