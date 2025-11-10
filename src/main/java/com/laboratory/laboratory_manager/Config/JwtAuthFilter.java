package com.laboratory.laboratory_manager.Config;

import com.laboratory.laboratory_manager.Data.Repositories.AdminRepo;
import com.laboratory.laboratory_manager.Data.Repositories.EmployeeRepo;
import com.laboratory.laboratory_manager.Utils.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static java.lang.System.out;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final AdminRepo adminRepo;
    private final EmployeeRepo employeeRepo;

    public JwtAuthFilter(JwtUtil jwtUtil, AdminRepo adminRepo, EmployeeRepo employeeRepo) {
        this.jwtUtil = jwtUtil;
        this.adminRepo = adminRepo;
        this.employeeRepo = employeeRepo;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterchain)
            throws ServletException, IOException {

        String hToken = request.getHeader("Authorization");

        if (hToken == null) {
            filterchain.doFilter(request, response);
            return;
        }

        if (!hToken.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");
            response.getWriter().write("{\"success\": false, \"message\": \"Invalid token format. Use 'Bearer <token>'\"}");
            return;
        }

        try {
            String token = hToken.substring(7);
            String username = jwtUtil.extractUsername(token);
            boolean isTokenValid = jwtUtil.validateToken(token, username);

            if (!isTokenValid) {
                SecurityContextHolder.clearContext();
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"success\": false, \"message\": \"Token expired or invalid\"}");
                return;
            }

            Integer userId = jwtUtil.extractUserId(token);
            String role = jwtUtil.extractRole(token);

            if (SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = null;

                if ("ADMIN".equals(role)) {
                    var admin = adminRepo.findByUserName(username);
                    if (admin != null) {
                        userDetails = new AdminDetails(username, userId, role);
                    }
                } else if ("EMPLOYEE".equals(role)) {
                    var employee = employeeRepo.findByUserName(username);
                    if (employee != null) {
                        userDetails = new EmployeeDetails(username, userId, role);
                    }
                }

                if (userDetails != null) {
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails, null, userDetails.getAuthorities());
                    authentication.setDetails(new WebAuthenticationDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"success\": false, \"message\": \"Authentication failed: " + e.getMessage() + "\"}");
            SecurityContextHolder.clearContext();
            return;
        }

        filterchain.doFilter(request, response);
    }
}

