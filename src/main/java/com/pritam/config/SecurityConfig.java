package com.pritam.config;

import com.pritam.security.CustomUserDetailsService;
import com.pritam.security.JwtAuthenticationFilter;
import com.pritam.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    @Value("${cors.allowed.origins:http://127.0.0.1:5500}")
    private String corsAllowedOrigins;

    // ✅ Password encoder
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ✅ Authentication manager
    @Bean
    public AuthenticationManager authenticationManager() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(authProvider);
    }

    // ✅ JWT filter
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter(jwtUtil, userDetailsService);
    }

    // ✅ Main Security Filter Chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF (for REST APIs)
            .csrf(csrf -> csrf.disable())

            // Enable CORS
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))

            // Stateless JWT sessions
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth -> auth
                    // 🌐 Public endpoints first
                    .requestMatchers(
                        "/api/admins/register",
                        "/api/admins/login",
                        "/swagger-ui/**",
                        "/v3/api-docs/**",
                        "/h2-console/**"
                        
                    ).permitAll()

                    // 👑 Super Admin only
                    .requestMatchers("/api/admins/delete/**").hasRole("SUPER_ADMIN")

                    // 🔐 Admin & Super Admin
                    .requestMatchers("/api/admins/**").hasAnyRole("ADMIN", "SUPER_ADMIN")
                    .requestMatchers("/api/persons/**").hasAnyRole("ADMIN", "SUPER_ADMIN")

                    // 🔒 Authenticated endpoints
                    .requestMatchers(
                        "/api/events/add",
                        "/api/events/delete/**",
                        "/api/events/update/{eventId}"
                    ).hasAnyRole("ADMIN", "SUPER_ADMIN")
                    .requestMatchers(
                    		"/api/events/happened",
                            "/api/events/upcoming",
                            "/api/events/search/**",
                            "/api/events/all",
                            "/api/events/{eventId}"
                    		).permitAll()
                    // Everything else
                    .anyRequest().authenticated()
                )

            .exceptionHandling(ex -> ex
            	    .authenticationEntryPoint(authenticationEntryPoint())
            	    .accessDeniedHandler(accessDeniedHandler())
            	)
            // Disable frame options (for H2 Console)
            .headers(headers -> headers.frameOptions(frame -> frame.disable()))

            // Add JWT filter before UsernamePasswordAuthenticationFilter
            .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ✅ Custom JSON Access Denied Handler
    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return (request, response, accessDeniedException) -> {
            response.setStatus(403);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Access Denied - You are not authorized to access this resource.\"}");
        };
    }

    // ✅ Dynamic CORS Configuration
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(Arrays.asList(corsAllowedOrigins.split(",")));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        config.setExposedHeaders(List.of("Authorization"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
    
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return (request, response, authException) -> {
            response.setStatus(401);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Unauthorized - Please login first.\"}");
        };
    }
}
