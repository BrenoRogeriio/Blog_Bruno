package com.blogbruno.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Libera o que é público: Home, página de leitura e arquivos estáticos
                        .requestMatchers("/", "/post/**", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/h2-console/**").permitAll()

                        // Bloqueia o resto (salvar, editar, excluir, novo-post)
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .defaultSuccessUrl("/", true) // Força ir para a home após logar
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/") // Volta para a home após sair
                        .permitAll()
                )
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // O usuário do seu irmão com a nova senha forte
        UserDetails user = User.withUsername("Bruno Vinicius")
                .password("{bcrypt}$2a$12$0eS5Z1srRBLBXF6tsTHetOCGy2c6OO6gjfhK6iONJyFTQmSVixA76") // Trocaremos o {noop} pelo {bcrypt} depois!
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}