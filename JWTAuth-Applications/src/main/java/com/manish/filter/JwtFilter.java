package com.manish.filter;

import java.io.IOException;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.manish.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
    private  JwtService jwtService;

	@Override
	protected void doFilterInternal(
	        HttpServletRequest request,
	        HttpServletResponse response,
	        FilterChain filterChain)
	        throws ServletException, IOException {

	    String authHeader = request.getHeader("Authorization");

	    System.out.println("JWT Filter Executed");
	    System.out.println("Header = " + authHeader);

	    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	        filterChain.doFilter(request, response);
	        return;
	    }

	    String token = authHeader.substring(7);

	    try {

	        String email = jwtService.extractUsername(token);

	        System.out.println("Email = " + email);

	        if (email != null
	                && SecurityContextHolder.getContext().getAuthentication() == null
	                && jwtService.isTokenValid(token)) {

	            UsernamePasswordAuthenticationToken authentication =
	                    new UsernamePasswordAuthenticationToken(
	                            email,
	                            null,
	                            Collections.emptyList());

	            SecurityContextHolder.getContext()
	                    .setAuthentication(authentication);

	            System.out.println("Authentication Set Successfully");
	        }

	    } catch (Exception e) {

	        System.out.println("JWT Error = " + e.getMessage());
	    }

	    filterChain.doFilter(request, response);
	}
}