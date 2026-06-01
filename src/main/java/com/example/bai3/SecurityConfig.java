package com.example.bai3;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Trang chủ "/" cho phép truy cập công khai
                        .requestMatchers("/").permitAll()
                        // Các endpoint khác yêu cầu đăng nhập
                        .anyRequest().authenticated()
                )
                // Form login mặc định
                .formLogin(Customizer.withDefaults())
                // Cho phép test nhanh bằng Basic Auth
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
