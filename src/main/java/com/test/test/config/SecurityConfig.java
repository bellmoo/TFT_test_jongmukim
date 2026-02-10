package com.test.test.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // 1) 누구나 접근 허용
                        .requestMatchers("/login", "/api/db-check", "/css/**", "/js/**", "/images/**", "/actuator/health").permitAll()

                        // 2) ✅ 관리자만 접근
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // 3) 로그인한 사용자(ADMIN/USER)만 접근
                        .requestMatchers("/customers/**").hasAnyRole("ADMIN", "USER")

                        // 4) 나머지는 일단 허용 (초기 단계)
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/customers", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                );

        return http.build();
    }
}
