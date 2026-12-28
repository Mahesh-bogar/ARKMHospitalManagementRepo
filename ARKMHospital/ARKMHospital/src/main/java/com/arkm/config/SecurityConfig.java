
package com.arkm.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;

	// Password Encoder
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// Security Configuration
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())

				.cors(cors -> cors.configurationSource(corsConfigurationSource()))

				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.authorizeHttpRequests(auth -> auth

						// Allow CORS preflight requests
						.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

						// Public APIs
						.requestMatchers("/auth/**", "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**", "/error")
						.permitAll()

						// Doctor and Department: Read-only access
						.requestMatchers(HttpMethod.GET, "/doctor/getAll", "/doctor/getById/**", "/department/getAll",
								"/department/getById/**")
						.hasAnyRole("ADMIN", "PATIENT")

						// Patient-specific APIs
						.requestMatchers("/patient/profile/**", "/appointment/patient/**", "/bill/patient/**",
								"/prescription/patient/**")
						.hasRole("PATIENT")

						// Patient books an appointment
						.requestMatchers(HttpMethod.POST, "/appointment/add").hasRole("PATIENT")

						// Admin appointment management
						.requestMatchers("/appointment/approve/**", "/appointment/reject/**", "/appointment/getAll")
						.hasAnyRole("ADMIN","PATIENT")

						// Admin-only management APIs
						.requestMatchers("/admin/**", "/doctor/**", "/department/**", "/patient/**", "/bill/**",
								"/prescription/**", "/appointment/**")
						.hasRole("ADMIN")

						// All remaining APIs require authentication
						.anyRequest().authenticated())

				// Add JWT Filter
				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	// CORS Configuration
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

		CorsConfiguration configuration = new CorsConfiguration();

		configuration.setAllowedOrigins(List.of("http://localhost:5173"));

		configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

		configuration.setAllowedHeaders(List.of("*"));

		configuration.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

		source.registerCorsConfiguration("/**", configuration);

		return source;
	}
}

