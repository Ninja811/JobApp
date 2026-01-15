package com.avinash.JobApp.security;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.avinash.JobApp.user.entity.User;
import com.avinash.JobApp.user.entity.UserRole;
import com.avinash.JobApp.user.repository.UserRepository;
import com.avinash.JobApp.user.repository.UserRoleRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserRoleRepository userRoleRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		User user = userRepository.findByEmail(username)
				.orElseThrow(() -> new UsernameNotFoundException("User Not Found with this email: " + username));

		List<UserRole> userRoles = userRoleRepository.findByUser_Id(user.getId());
		List<SimpleGrantedAuthority> authorities = userRoles.stream()
				.map(userRole -> new SimpleGrantedAuthority("ROLE_" + userRole.getRole().getName()))
				.collect(Collectors.toList());

		return new CustomUserDetails(user, authorities);
	}
}