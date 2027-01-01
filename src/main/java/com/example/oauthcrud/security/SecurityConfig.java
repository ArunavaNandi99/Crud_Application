package com.example.oauthcrud.security;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.http.converter.FormHttpMessageConverter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.client.endpoint.DefaultAuthorizationCodeTokenResponseClient;
import org.springframework.security.oauth2.client.http.OAuth2ErrorResponseErrorHandler;
import org.springframework.security.oauth2.core.http.converter.OAuth2AccessTokenResponseHttpMessageConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.util.StreamUtils;
import org.springframework.web.client.RestTemplate;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/error", "/oauth2/**", "/login/**").permitAll()
                        .anyRequest().authenticated())
                .oauth2Login(oauth -> oauth
                        .tokenEndpoint(t -> t.accessTokenResponseClient(accessTokenResponseClient()))
                        .defaultSuccessUrl("/api/user/profile", true))
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID"));
        return http.build();
    }

    @Bean
    DefaultAuthorizationCodeTokenResponseClient accessTokenResponseClient() {
        RestTemplate rt = new RestTemplate(List.of(
                new FormHttpMessageConverter(),
                new OAuth2AccessTokenResponseHttpMessageConverter()));
        rt.setRequestFactory(
                new BufferingClientHttpRequestFactory(new SimpleClientHttpRequestFactory()));
        rt.setErrorHandler(new OAuth2ErrorResponseErrorHandler());
        rt.getInterceptors().add((req, body, exec) -> {
            ClientHttpResponse res = exec.execute(req, body);
            if (res.getStatusCode().isError()) {
                System.out.println("Token URL: " + req.getURI());
                System.out.println("Status: " + res.getStatusCode());
                System.out.println("Body: "
                        + StreamUtils.copyToString(res.getBody(), StandardCharsets.UTF_8));
            }
            return res;
        });

        var client = new DefaultAuthorizationCodeTokenResponseClient();
        client.setRestOperations(rt);
        return client;
    }
}