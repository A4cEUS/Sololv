package com.fitnessrpg.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserDetailsServiceImpl userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        String requestPath = request.getRequestURI();
        log.debug("JWT Filter processing request: {}", requestPath);
        
        try {
            String jwt = getJwtFromRequest(request);
            
            if (!StringUtils.hasText(jwt)) {
                log.debug("No JWT token found in request");
                filterChain.doFilter(request, response);
                return;
            }
            
            log.debug("JWT token found, validating...");
            
            if (jwtUtil.validateToken(jwt)) {
                log.debug("JWT token is valid, extracting email...");
                String email = jwtUtil.extractEmail(jwt);
                log.debug("Extracted email: {}", email);
                
                var userDetails = userDetailsService.loadUserByUsername(email);
                log.debug("User details loaded: {}", userDetails.getUsername());
                
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                SecurityContextHolder.getContext().setAuthentication(authentication);
                log.debug("Authentication set in SecurityContext for user: {}", email);
            } else {
                log.warn("JWT token validation failed");
            }
        } catch (Exception ex) {
            log.error("Could not set user authentication in security context", ex);
            // Don't clear SecurityContext here - let it fail naturally
        }
        
        filterChain.doFilter(request, response);
    }

    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        log.debug("Authorization header: {}", bearerToken != null ? "Present" : "Missing");
        
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            String token = bearerToken.substring(7);
            log.debug("Extracted token (first 20 chars): {}...", token.length() > 20 ? token.substring(0, 20) : token);
            return token;
        }
        
        return null;
    }
}