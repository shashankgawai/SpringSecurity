package com.shashu.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.shashu.entityes.User;
import com.shashu.reposity.UserRepo;

@Service
public class MyUserDetailService implements UserDetailsService {

	@Autowired
	UserRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Optional<User> user1 = userRepo.findByUsername(username);

		if (user1.isPresent()) {
			User userobject = user1.get();
			return org.springframework.security.core.userdetails.User.builder().username(userobject.getUsername())
					.password(userobject.getPassword()).roles(userobject.getRole()).build();
		}

		else {
			throw new UsernameNotFoundException(username);
		}
	}

}
