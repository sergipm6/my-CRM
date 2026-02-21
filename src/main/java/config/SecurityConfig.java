package config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.context.annotation.Bean;

@Configuration
public class SecurityConfig {

   /* @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable() // Desactiva CSRF para permitir POST desde JS
                .authorizeHttpRequests((authz) -> authz
                        .anyRequest().permitAll() // Permite todas las rutas
                );
        return http.build();
    }*/
   @Bean
   public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       http
               .authorizeHttpRequests(auth -> auth
                       .anyRequest().permitAll() // <-- Esto permite entrar a todo sin login
               )
               .csrf(csrf -> csrf.disable()) // Desactiva CSRF para que los formularios funcionen
               .formLogin(form -> form.disable()); // Desactiva el formulario de login

       return http.build();
   }
}