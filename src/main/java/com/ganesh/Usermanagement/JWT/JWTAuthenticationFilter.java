package com.ganesh.Usermanagement.JWT;

import com.ganesh.Usermanagement.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtService;

    @Autowired
    private UserRepository userRepository;



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        String jwttoken = null;
        Long userId = null;

        if(authHeader != null && authHeader.startsWith("Bearer ")){
            jwttoken = authHeader.substring(7);
        }

        if(jwttoken == null){
            Cookie[] cookies = request.getCookies();
            if(cookies != null){
                for(Cookie cookie : cookies){
                    if("JWT".equals(cookie.getName())){
                        jwttoken = cookie.getValue();
                        break;
                    }
                }
            }
        }

        if(jwttoken == null) {
            filterChain.doFilter(request,response);
            return;
        }

        userId = jwtService.extractUserId(jwttoken);

        if(userId != null && SecurityContextHolder.getContext().getAuthentication() == null){
            var userDetails = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found with "));

            if(jwtService.verifyToken(jwttoken,userDetails)){
                List<GrantedAuthority> authorities = userDetails.getRoles()
                        .stream()
                        .map(SimpleGrantedAuthority::new)
                        .collect(Collectors.toList());

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails,null,authorities);

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authToken);

            }

        }
        filterChain.doFilter(request,response);
    }
}
