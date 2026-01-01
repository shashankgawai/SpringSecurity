package com.shashu.config;

import java.net.Authenticator;
import java.security.Security;
import java.text.Normalizer.Form;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity.RequestMatcherConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.shashu.service.MyUserDetailService;

@Configuration
public class Config {
	
	@Autowired
	MyUserDetailService myUserDetailService;

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

//	@Bean
//	UserDetailsService userDetailsService() {
//		UserDetails admin = User.builder().username("pani").password(passwordEncoder().encode("111")).roles("ADMIN")
//				.build();
//
//		UserDetails user1 = User.builder().username("hima").password(passwordEncoder().encode("222")).roles("USER")
//				.build();
//
//		return new InMemoryUserDetailsManager(admin, user1);
//
//	}

//	@Bean
//	public UserDetailsService userDetailsService()
//	{
//		return myUserDetailService;
//	}
	
	@Bean
	public AuthenticationProvider authenticationProvider()
	{
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(myUserDetailService);
		provider.setPasswordEncoder(passwordEncoder());
		
		return provider;
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity security) {

		return security

				.csrf(csrf -> csrf.disable())

				.authorizeHttpRequests(auth -> auth
				        .requestMatchers("/login", "/home", "/register/**").permitAll()
				        .requestMatchers("/admin/**").hasRole("ADMIN")
				        .requestMatchers("/user/**").hasRole("USER")
				        .anyRequest().authenticated()
				)

				.formLogin(form -> form
				        .loginPage("/login")
				        .successHandler(new SucsessHandler())   // ✅ IMPORTANT FIX
				        .permitAll()
				)

				.logout(logout -> logout
				        .logoutUrl("/logout")
				        .logoutSuccessUrl("/login")
				        .invalidateHttpSession(true)
				        .deleteCookies("JSESSIONID")
				)

				.build();

	}
}

//
//.csrf(csrf->csrf.disable())
//
//.authorizeHttpRequests(auth -> auth
//
//		.requestMatchers("/home","/register/**").permitAll()
//		.requestMatchers("/admin/**").hasRole("ADMIN")
//		.requestMatchers("/user/**").hasRole("USER").anyRequest().authenticated())
//.formLogin(form -> form
//		.loginPage("/login")
//		.successHandler(new SucsessHandler())
//		.permitAll())
//
//.build();