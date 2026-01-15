package com.avinash.JobApp.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.avinash.JobApp.auth.dto.LoginRequest;
import com.avinash.JobApp.auth.dto.RegisterRequest;
import com.avinash.JobApp.security.CustomUserDetails;
import com.avinash.JobApp.user.entity.Role;
import com.avinash.JobApp.user.entity.User;
import com.avinash.JobApp.user.entity.UserRole;
import com.avinash.JobApp.user.repository.RoleRepository;
import com.avinash.JobApp.user.repository.UserRepository;
import com.avinash.JobApp.user.repository.UserRoleRepository;

@Service
public class AuthService {

	@Autowired
	public AuthenticationManager authenticationManager;

	@Autowired
	public UserRepository userRepository;

	@Autowired
	public RoleRepository roleRepository;

	@Autowired
	public UserRoleRepository userRoleRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	public JwtService jwtservice;

	public String login(LoginRequest request) {

		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

		CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();

		return jwtservice.generateToken(customUserDetails);
	}

	public void register(RegisterRequest request) {

		if (userRepository.findByEmail(request.getEmail()).isPresent()) {
			throw new RuntimeException("Email Already Registered");
		}

		User user = new User(request.getEmail(), passwordEncoder.encode(request.getPassword()));
		user = userRepository.save(user);

		Role role = roleRepository.findByName(request.getRole())
				.orElseThrow(() -> new RuntimeException("Role Not Found: " + request.getRole()));

		UserRole userRole = new UserRole(user, role);
		userRoleRepository.save(userRole);
	}
}