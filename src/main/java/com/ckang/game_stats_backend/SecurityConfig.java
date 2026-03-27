package com.ckang.game_stats_backend; // 🔴 請確認這行與你的實際 package 路徑一致

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

  // 1. 加密器 Bean
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  // 2. 過濾鏈 Bean (這一個就夠了，不要寫兩遍！)
  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable()) // 關閉 CSRF 以便 React 發送 POST
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/auth/**").permitAll() // 放行登入註冊
            .requestMatchers("/api/matches/**").permitAll() // 暫時放行戰績
            .anyRequest().authenticated() // 其他才需要驗證
        );
    return http.build();
  }
}