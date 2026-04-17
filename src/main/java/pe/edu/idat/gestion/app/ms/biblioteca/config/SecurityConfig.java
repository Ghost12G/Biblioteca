package pe.edu.idat.gestion.app.ms.biblioteca.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import pe.edu.idat.gestion.app.ms.biblioteca.security.CustomUserDetailsService;
import pe.edu.idat.gestion.app.ms.biblioteca.security.JwtAuthFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    
    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    
    @Autowired
    private JwtAuthFilter jwtAuthFilter;
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(customUserDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authorizeHttpRequests(authz -> authz
                        // Rutas públicas
                        .requestMatchers(HttpMethod.POST, "/api/v1/auth/registro").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/auth/login").permitAll()
                        
                        // Swagger/OpenAPI
                        .requestMatchers("/swagger-ui**", "/swagger-ui/**", "/v3/api-docs**", "/v3/api-docs/**").permitAll()
                        .requestMatchers("/swagger-ui.html", "/webjars/**").permitAll()
                        
                        // Rutas protegidas de Admin
                        .requestMatchers(HttpMethod.POST, "/api/v1/libros/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/libros/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/libros/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/prestamos/**").hasRole("ADMIN")
                        
                        // Rutas de lectura disponibles para todos autenticados
                        .requestMatchers(HttpMethod.GET, "/api/v1/libros/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/v1/usuarios/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/v1/prestamos/**").authenticated()
                        
                        // Requerir autenticación para todo lo demás
                        .anyRequest().authenticated()
                )
                .authenticationProvider(authenticationProvider());
        
        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}
