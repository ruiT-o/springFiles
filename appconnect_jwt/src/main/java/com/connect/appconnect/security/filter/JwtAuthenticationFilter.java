package com.connect.appconnect.security.filter;

import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

//import javax.crypto.SecretKey;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.connect.appconnect.entities.User;
//import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static com.connect.appconnect.security.TokenJwtConfig.*; 


//para autenticar y generar el token cuando el user haec login

public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter{

    private AuthenticationManager authenticationManager;
    //desde jwt page github
    // private static final SecretKey SECRET_KEY = Jwts.SIG.HS256.key().build();
    // private static final String PREFIX_TOKEN = "Bearer ";
    // private static final String HEADER_AUTHORIZATION = "Authorization ";

    public JwtAuthenticationFilter(AuthenticationManager authenticationManager) {
        
        this.authenticationManager = authenticationManager; 
        setFilterProcessesUrl("/api/login"); // ← agrega esta línea
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {
                
        User user = null;
        String username = null;
        String password = null;

       
            try {
                user = new ObjectMapper().readValue(request.getInputStream(), User.class);
                username = user.getUsername();
                password = user.getPassword(); 
            } catch (StreamReadException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            } catch (DatabindException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            } //a esta linea se le puso le try y catch
            
     

        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username , password);
        
        return authenticationManager.authenticate(authenticationToken); 
    }

    @Override//si sale bien 
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
            Authentication authResult) throws IOException, ServletException {
                //user de spring security
        org.springframework.security.core.userdetails.User user = (org.springframework.security.core.userdetails.User)authResult.getPrincipal();  //user de spring security
        String username = user.getUsername();
                //para los claims
       Collection<? extends GrantedAuthority> roles = authResult.getAuthorities();

       Claims claims = Jwts.claims()  //aqui no va ni correo ni tarjetas

       .add("authorities", new ObjectMapper().writeValueAsString(roles))//serializando
       .add("username", username)
       .build();
       
       //claims.put("authorities", roles);

        String token = Jwts.builder()
                    .subject(username)
                    .claims(claims)
                    .expiration(new Date(System.currentTimeMillis() + 3600000)) //horas en este caso vale una hora
                    .issuedAt(new Date())
                    .signWith(SECRET_KEY)
                    .compact();

        response.addHeader(HEADER_AUTHORIZATION, PREFIX_TOKEN + token);//el Bearer va con el esapcio 

        Map<String, String> body = new HashMap<>();
        body.put("token", token);
        body.put("username", username);
        body.put("message", String.
        format("holas %s has iniciado sesion con exito", username));

        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
        response.setContentType(CONTENT_TYPE);
        response.setStatus(200);
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException failed) throws IOException, ServletException {
        Map<String, String> body = new HashMap<>();
        body.put("message", "error, username o password incorrecto");
        body.put("error", failed.getMessage());

        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
        response.setStatus(401);
        response.setContentType(CONTENT_TYPE);
    }

    
}
