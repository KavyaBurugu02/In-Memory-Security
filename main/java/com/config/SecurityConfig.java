//package com.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//
//@Configuration
//public class SecurityConfig {
//	@Bean
//	public UserDetailsService userDetailService() {
//		UserDetails user1 = User.builder()
//				            .username("Kavya")
//				            .password(passwordEncoder().encode("Kavya123"))
//				            .build();
//		UserDetails user2 = User.builder()
//	            .username("John")
//	            .password(passwordEncoder().encode("John123")).build();
//		UserDetails user3 = User.builder()
//	            .username("Ramen")
//	            .password(passwordEncoder().encode("John123")).build();
//		System.out.println("Kavya Password" +passwordEncoder().encode("Kavya123"));
//		System.out.println(passwordEncoder().encode("John123"));
//		System.out.println(passwordEncoder().encode("John123"));
//		return new InMemoryUserDetailsManager(user1,user2);		
//	}
//	@Bean
//	public SecurityFilterChain defaulSecurityFilterChain(HttpSecurity http) throws Exception
//	{
//		 http.
//			authorizeHttpRequests(authorize->
//										authorize
//												.requestMatchers("/hi","/bye")
//												.authenticated()
//			                                    .requestMatchers("/open")
//			                                    .permitAll()
//			                                    .requestMatchers("/noAccess")
//			                                    .denyAll())
//			.formLogin(Customizer.withDefaults()) //gives default login page to browser
//			.httpBasic(Customizer.withDefaults()); //to pass username & password  in headers in postman
//		 return http.build();
//	}
//	@Bean
//	public PasswordEncoder passwordEncoder()
//	{
//		return new BCryptPasswordEncoder();
//	}
//
//}
