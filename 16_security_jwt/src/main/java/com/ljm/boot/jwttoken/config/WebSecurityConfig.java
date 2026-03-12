package com.ljm.boot.jwttoken.config;

import com.ljm.boot.jwttoken.filter.JwtAuthenticationTokenFilter;
import com.ljm.boot.jwttoken.security.MyAuthExcetion;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.annotation.Resource;

/**
 * Spring Security 6 / Spring Boot 4 配置（不再使用 WebSecurityConfigurerAdapter）
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig {

    @Resource
    private MyAuthExcetion.MyAuthenticationEntry myAuthenticationEntry;

    @Resource
    private MyAuthExcetion.MyAccessDenied myAccessDenied;

    @Resource
    private IgnoreSecurityPropetties ignoreSecurityPropetties;

    @Resource
    private JwtAuthenticationTokenFilter jwtAuthenticationTokenFilter;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public org.springframework.security.web.SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        String[] all = ignoreSecurityPropetties.getAll().toArray(new String[0]);
        String[] get = ignoreSecurityPropetties.getGet().toArray(new String[0]);
        String[] post = ignoreSecurityPropetties.getPost().toArray(new String[0]);

        httpSecurity
                .csrf(csrf -> csrf.disable())
                .cors(cors -> {})
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(myAuthenticationEntry)
                        .accessDeniedHandler(myAccessDenied))
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> {
                    if (all.length > 0) {
                        auth.requestMatchers(all).permitAll();
                    }
                    if (get.length > 0) {
                        auth.requestMatchers(HttpMethod.GET, get).permitAll();
                    }
                    if (post.length > 0) {
                        auth.requestMatchers(HttpMethod.POST, post).permitAll();
                    }
                    auth.anyRequest().authenticated();
                })
                .headers(headers -> headers.cacheControl(cache -> {}));

        httpSecurity.addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return httpSecurity.build();
    }
}
