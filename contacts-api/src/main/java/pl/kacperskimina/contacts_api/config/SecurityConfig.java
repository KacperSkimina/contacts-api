package pl.kacperskimina.contacts_api.config; // upewnij się, że pakiet się zgadza

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Wyłączamy CSRF dla uproszczenia testów w Swaggerze/Postmanie
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll() // Swagger dostępny bez hasła
                        .anyRequest().authenticated() // Wszystko inne wymaga hasła
                )
                .httpBasic(withDefaults()) // Włączamy proste logowanie (okienko w przeglądarce)
                .formLogin(withDefaults()); // Włączamy formularz logowania

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Tworzymy użytkownika "na sztywno" w pamięci
        UserDetails user = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("password")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}