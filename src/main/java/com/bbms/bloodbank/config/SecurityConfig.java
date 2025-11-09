package com.bbms.bloodbank.config;


import com.bbms.bloodbank.jwt.JwtAuthenticationFilter;
import com.bbms.bloodbank.service.CustomAdminDetailsService;
import com.bbms.bloodbank.service.CustomDonorDetailsService;
import com.bbms.bloodbank.service.CustomHospitalDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    private final CustomAdminDetailsService adminDetailsService;
    private final CustomDonorDetailsService donorDetailsService;
    private final CustomHospitalDetailsService hospitalDetailsService;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Autowired
    public SecurityConfig(CustomAdminDetailsService adminDetailsService,
                          CustomDonorDetailsService donorDetailsService,
                          CustomHospitalDetailsService hospitalDetailsService,
                          JwtAuthenticationFilter jwtAuthenticationFilter,
                          JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint) {
        this.adminDetailsService = adminDetailsService;
        this.donorDetailsService = donorDetailsService;
        this.hospitalDetailsService = hospitalDetailsService;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .exceptionHandling(ex -> ex.authenticationEntryPoint(jwtAuthenticationEntryPoint))
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Public endpoints
                        .requestMatchers(
                                "/api/auth/**",                    // register, login, verify OTP
                                "/api/donors/register",
                                "/api/acceptors/register",
                                "/api/hospitals/register"
                        ).permitAll()
                        // Role-based access
                        .requestMatchers("/api/donors/**").hasAnyRole("DONOR", "ADMIN")
                        .requestMatchers("/api/acceptors/**").hasAnyRole("ACCEPTOR", "ADMIN")
                        .requestMatchers("/api/hospitals/**").hasAnyRole("HOSPITAL", "ADMIN")
                        .anyRequest().authenticated()
                );

        // Register authentication providers
        http.authenticationProvider(adminAuthProvider());
        http.authenticationProvider(donorAuthProvider());
        http.authenticationProvider(hospitalAuthProvider());

        // JWT filter before UsernamePasswordAuthenticationFilter
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ---------------------- Authentication Providers ----------------------

    @Bean
    public DaoAuthenticationProvider adminAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(adminDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public DaoAuthenticationProvider donorAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(donorDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public DaoAuthenticationProvider hospitalAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(hospitalDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // ---------------------- Utility Beans ----------------------

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

}
