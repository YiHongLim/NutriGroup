package coms309_roundtrip;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    protected SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorizeRequests ->
                        authorizeRequests
                                .requestMatchers(new AntPathRequestMatcher("/food/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/groups/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/users/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/socialMedia/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/comments/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/likes/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/notification/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/PersonalGoal/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/api/barcode/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/chat/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/posts/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/swagger-ui/index.html/**")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/swagger-ui-custom.html")).permitAll()
                                .requestMatchers(new AntPathRequestMatcher("/**")).permitAll()

                                .anyRequest().authenticated()
                );

        return http.build();
    }
}
