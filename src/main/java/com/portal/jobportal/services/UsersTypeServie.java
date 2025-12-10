package com.portal.jobportal.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.portal.jobportal.entity.UsersType;
import com.portal.jobportal.repository.UsersTypeRepository;

@Service
public class UsersTypeServie {
	
	
	private final UsersTypeRepository usersTepeRepository ;
	
	public UsersTypeServie(UsersTypeRepository usersTypeRepository)
	{
		this.usersTepeRepository = usersTypeRepository;
	}
	
	public List<UsersType> getAll()
	{
		return usersTepeRepository.findAll();
	}
	

}
