
package com.test.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.test.dto.RegisterRequest;
import com.test.entity.AppUser;
import com.test.entity.Role;
import com.test.repository.UserRepository;
import com.test.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import com.test.dto.LoginRequest;
import com.test.dto.AuthResponse;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtService jwtService;

	public String register(RegisterRequest request) {
		if (userRepository.findByusername(request.getUsername()).isPresent()) {
			return "Username already exists";
		}
		AppUser user = new AppUser();
		user.setUsername(request.getUsername());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole(Role.valueOf(request.getRole().toUpperCase()));
		userRepository.save(user);
		return "User registered successfully";
	}

	public AuthResponse login(LoginRequest request) {

		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(),
						request.getPassword()));

		String token = jwtService.generateToken(request.getUsername());

		return new AuthResponse(token);
	}
}
