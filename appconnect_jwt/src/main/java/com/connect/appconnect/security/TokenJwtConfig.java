package com.connect.appconnect.security;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;

public class TokenJwtConfig {

    public static final SecretKey SECRET_KEY = Jwts.SIG.HS256.key().build();//llave distinta 
//     public static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(
//     "Llave_Maestra_Super_Secreta_De_64_Bytes_Para_Mi_App_Connect".getBytes()
// );
    public static final String PREFIX_TOKEN = "Bearer ";
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String CONTENT_TYPE = "application/json";
}
 