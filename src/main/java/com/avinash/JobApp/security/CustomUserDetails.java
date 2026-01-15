package com.avinash.JobApp.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.avinash.JobApp.user.entity.User;

/* 
Spring Security does not know your User entity
A translator between your database user and Spring Security 
It does not care about your @Entity, @Table and our DB. It only understand one shape { UserDetails }.
So the real question is how do i present my user to spring security ? well.. we have created below an adapter
As we implemented the contract here UserDetails 
*/

public class CustomUserDetails implements UserDetails {

	private static final long serialVersionUID = 1L;

	private final User user;
	private final List<SimpleGrantedAuthority> authorities;

	public CustomUserDetails(User user, List<SimpleGrantedAuthority> authorities) {

		this.user = user;
		this.authorities = authorities;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public String getPassword() {
		return user.getPasswordHash();
	}

	@Override
	public String getUsername() {
		return user.getEmail();
	}

	@Override
	public boolean isEnabled() {
		return user.isActive();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	public Long getUserId() {
		return user.getId();
	}
}