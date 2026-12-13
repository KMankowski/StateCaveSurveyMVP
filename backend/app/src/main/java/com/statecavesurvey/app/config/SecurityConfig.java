package com.statecavesurvey.app.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.jwt.JwtClaimValidator;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Bean
  SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        /*
         * oauth2.jwt(Customizer.withDefaults())
         * causes Spring to go find a JwtDecoder bean.
         * if we provide one (we do below), it uses that,
         * else Spring uses a default JwtDecoder.
         */
        .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()))
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .csrf(csrf -> csrf.disable());
    return http.build();
  }

  @Bean
  JwtDecoder jwtDecoder(
      @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}") String issuer,
      @Value("${cognito.frontend-client-id}") String clientId) {

    /*
     * Finds Cognito's public keys for our user pool via the issuer URL (cached).
     * On every request, Spring Security calls decoder.decode(), which verifies the
     * token's signature with those keys first, then runs the validators below.
     */
    NimbusJwtDecoder decoder = NimbusJwtDecoder.withIssuerLocation(issuer).build();

    /*
     * A chain of validators to run against the JWT, all must pass!
     * Default validator validates: `exp`, `nbf`, `iss` matches issuer
     * token_use validates:
     * this is the `access_token` not `id_token` that Cognito gives to the frontend
     * client_id validates:
     * this is our exact frontend (NOT another client of the user pool)
     */
    decoder.setJwtValidator(
        new DelegatingOAuth2TokenValidator<>(
            JwtValidators.createDefaultWithIssuer(issuer),
            new JwtClaimValidator<String>("token_use", "access"::equals),
            new JwtClaimValidator<String>("client_id", clientId::equals)));
    return decoder;
  }
}
