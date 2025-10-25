package xyz.sadiulhakim.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import xyz.sadiulhakim.refreshToken.RefreshTokenService;

import java.util.List;

@Configuration
public class SecurityConfig {

    private final CustomAuthorizationFilter customAuthorizationFilter;
    private final AuthenticationProvider authenticationProvider;
    private final RefreshTokenService refreshTokenService;

    public SecurityConfig(CustomAuthorizationFilter customAuthorizationFilter,
                          AuthenticationProvider authenticationProvider, RefreshTokenService refreshTokenService) {
        this.customAuthorizationFilter = customAuthorizationFilter;
        this.authenticationProvider = authenticationProvider;
        this.refreshTokenService = refreshTokenService;
    }

    @Bean
    SecurityFilterChain config(HttpSecurity http) throws Exception {

        String[] permittedEndpoints = {
                "/", "/login",
                "/refreshToken",
                "/validate-token"
        };

        return http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> {
                    CorsConfigurationSource source = request -> {
                        CorsConfiguration configuration = new CorsConfiguration();
                        configuration.setAllowedOrigins(List.of("*"));
                        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
                        configuration.setAllowedHeaders(List.of("*"));
                        return configuration;
                    };

                    cors.configurationSource(source);
                })
                .authorizeHttpRequests(auth -> auth.requestMatchers(permittedEndpoints)
                        .permitAll())
                .authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.PATCH).denyAll())
                .authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.TRACE).denyAll())
                .authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.HEAD).denyAll())
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
                .authenticationProvider(authenticationProvider)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .logout(logout -> logout.logoutUrl("/logout").clearAuthentication(true).deleteCookies("Authorization"))
                .addFilterBefore(customAuthorizationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilter(new CustomAuthenticationFilter(authenticationProvider, refreshTokenService))
                .build();
    }
}
