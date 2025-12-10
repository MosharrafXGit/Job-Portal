package com.portal.jobportal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.portal.jobportal.entity.Users;
import com.portal.jobportal.entity.UsersType;

public class CustomUserDetails implements UserDetails{

	private final Users user;
	
	public CustomUserDetails(Users user)
	{
		this.user=user;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		UsersType usersType = user.getUserTypeId();
		List<SimpleGrantedAuthority> authorities = new ArrayList<>();
		authorities.add(new SimpleGrantedAuthority(usersType.getUserTypeName()));
		return authorities;
	}

	@Override
	public @Nullable String getPassword() {

		return user.getPassword();
	}

	@Override
	public String getUsername() {

		return user.getEmail();
	}
	
	public boolean isAccountExpired()
	{
		return true;
	}
	
	public boolean isAccountNonLocked()
	{
		return true;
	}
	
	public boolean isCredentialsNonExpired()
	{
		return true;
	}
	
	public boolean isEnabled()
	{
		return true;
	}

}
