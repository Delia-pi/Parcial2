package co.edu.usco.parcial2.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import co.edu.usco.parcial2.service.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/login**", "/register" , "/WEB-INF/**", "/css/**", "/js/**", "/images/**").permitAll()
                .requestMatchers("/").hasAnyAuthority("ROLE_ADMINISTRADOR", "ROLE_MEDICO", "ROLE_PACIENTE")
                .requestMatchers("/citas/new").hasAuthority("ROLE_ADMINISTRADOR")
                .requestMatchers("/citas/edit/**").hasAnyAuthority("ROLE_ADMINISTRADOR", "ROLE_PACIENTE")
                .requestMatchers("/citas/delete/**").hasAuthority("ROLE_ADMINISTRADOR")
                .requestMatchers("/medicos").hasAuthority("ROLE_ADMINISTRADOR")
                .requestMatchers("/medicos/new").hasAuthority("ROLE_ADMINISTRADOR")
                .requestMatchers("/medicos/edit/**").hasAuthority("ROLE_ADMINISTRADOR")
                .requestMatchers("/medicos/delete/**").hasAuthority("ROLE_ADMINISTRADOR")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/doLogin")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            )
            .exceptionHandling(ex -> ex
                .accessDeniedPage("/403")
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder builder =
            http.getSharedObject(AuthenticationManagerBuilder.class);
        builder.userDetailsService(userDetailsService)
               .passwordEncoder(passwordEncoder());
        return builder.build();
    }
}