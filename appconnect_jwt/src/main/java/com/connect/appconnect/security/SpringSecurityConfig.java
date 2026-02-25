package com.connect.appconnect.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import com.connect.appconnect.security.filter.JwtAuthenticationFilter;
import com.connect.appconnect.security.filter.JwtValidationFilter;

import java.util.Arrays;

@Configuration
@EnableMethodSecurity(prePostEnabled = true) // esto es para las anotaciones de seguridad en controllers o services 
public class SpringSecurityConfig {
    
    @Autowired//esto va despues
    private AuthenticationConfiguration authenticationConfiguration;

    AuthenticationManager authenticationManager() throws Exception{
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    PasswordEncoder passwordEncoder(){
    
        return new BCryptPasswordEncoder(); 
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        return http.authorizeHttpRequests((authz) ->authz
        

// --- 1. RUTAS PÚBLICAS ---
        // El registro debe ser lo primero para que cualquier invitado pueda crear su cuenta
            // --- 0. RUTAS PÚBLICAS (IMPORTANTE: VA PRIMERO) ---
        .requestMatchers("/", "/index").permitAll()
        .requestMatchers(HttpMethod.POST, "/api/users/registrer/**").permitAll()
        
        // --- 2. RUTAS DE PRODUCTOS (SEGURIDAD ESPECÍFICA) ---
        // Operaciones de escritura: Solo para ADMIN

        // .requestMatchers(HttpMethod.POST, "/api/products/**").hasRole("ADMIN")
        // .requestMatchers(HttpMethod.PUT, "/api/products/{id}").hasRole("ADMIN")
        // .requestMatchers(HttpMethod.DELETE, "/api/products/{id}").hasRole("ADMIN")
        
        // Operaciones de lectura: Para ambos roles (ADMIN y USER)
        // Nota: Poner {id} ayuda a que Spring entienda la ruta exacta

        // .requestMatchers(HttpMethod.GET, "/api/products/**", "/api/products/{id}").hasAnyRole("ADMIN", "USER")

        // --- 3. RUTAS DE USUARIOS ---
        // Gestión de usuarios: Solo ADMIN puede crear/modificar otros usuarios

        // .requestMatchers(HttpMethod.POST, "/api/users/**").hasRole("ADMIN")
        
        // Listado de usuarios: Aquí lo dejamos público según tu código original, 
        // pero ten cuidado: esto permite que cualquiera vea la lista de tus usuarios.
      
        .requestMatchers(HttpMethod.GET, "/api/users/**").permitAll()
     


        .anyRequest().authenticated())
        .addFilter(new JwtAuthenticationFilter(authenticationManager()))//esto tambien va despues
        .addFilter(new JwtValidationFilter(authenticationManager()))//esto tambien va despues
        .csrf(config -> config.disable())//para evitar vulnerabilidades
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .sessionManagement(management -> management
        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)) //sesion http sin estado
        .build();

    } 

    //PARA LOS CORS
    @Bean
    CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration(); 
    config.setAllowedOriginPatterns (Arrays.asList( "*"));
    config.setAllowedOrigins(Arrays.asList("http://localhost:5173", "http://localhost:4200")); // O 5173 con esto no es necesario el crossOrigins
    config.setAllowedMethods(Arrays.asList("GET", "POST", "DELETE", "PUT", "OPTIONS"));
    config.setAllowedHeaders(Arrays.asList( "Authorization", "Content-Type"));
    config.setAllowCredentials(true);
    
    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration ("/**", config);
    return source;   
    }
    
    @Bean
    FilterRegistrationBean<CorsFilter> corsFilter(){
    FilterRegistrationBean<CorsFilter> corsBean = new FilterRegistrationBean<>(
    new CorsFilter(corsConfigurationSource()));
    corsBean. setOrder(Ordered.HIGHEST_PRECEDENCE);
    return corsBean;
    }

}
  