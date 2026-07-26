package com.StudentManagement.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.StudentManagement.dto.LoginRequest;
import com.StudentManagement.dto.LoginResponse;
import com.StudentManagement.dto.RegisterRequest;
import com.StudentManagement.entity.Refresh_tokens;
import com.StudentManagement.entity.Users;
import com.StudentManagement.enums.Role;
import com.StudentManagement.repository.RefreshTokenRepository;
import com.StudentManagement.repository.UsersRepository;
import com.StudentManagement.security.JwtUtil;

@Service
public class UsersService {

    @Autowired
    private UsersRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;
  
    @Autowired
    private RefreshTokenRepository refreshRepo1;
   
    public Users registerUser(RegisterRequest request) {

        
        Users existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser != null) {
        	throw new IllegalStateException("Email already registered");
        }

        if (request.getEmail() == null || request.getPassword() == null) {
            throw new IllegalArgumentException("Email and Password are required");
        }

        Users user = new Users();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        if(request.getRole() == null) {
        	user.setRole(Role.STUDENT);
        }
        else{
        		user.setRole(request.getRole());
        	}
        
        user.setActive(request.getActive() != null ? request.getActive() : true);
        
        
        if (request.getEmail() == null || request.getPassword() == null) {
            throw new IllegalArgumentException("Email and Password are required");
        }
        return userRepository.save(user);
    }

    
    public LoginResponse loginUser(LoginRequest logindata) {

        Users user = userRepository.findByEmail(logindata.getEmail());

        if (user == null || !passwordEncoder.matches(logindata.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        if (!user.getActive()) {
            throw new RuntimeException("Account is inactive");
        }

        String token = jwtUtil.generateToken(user.getEmail());



        String refreshTokenValue = jwtUtil.generateRefreshToken(user.getEmail());

        Refresh_tokens refreshToken = new Refresh_tokens();
        refreshToken.setUser(user);
        refreshToken.setToken(refreshTokenValue);
        refreshToken.setExpiryDate(LocalDateTime.now().plusDays(7));
        refreshToken.setRevoked(false);

        refreshRepo1.save(refreshToken);

        
        
        
        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setEmail(user.getEmail());
        response.setRole(user.getRole()); 
        response.setMessage("Login successful");

        return response;
    }

 
     public String refreshToken(String refreshTokenValue) {

         Refresh_tokens token = refreshRepo1.findByToken(refreshTokenValue);

         if (token == null || token.getRevoked()) {
             throw new RuntimeException("Invalid refresh token");
         }

         if (token.getExpiryDate().isBefore(LocalDateTime.now())) {
             throw new RuntimeException("Refresh token expired");
         }

         String email = token.getUser().getEmail();

         
         return jwtUtil.generateToken(email);
     }


    
      public void logout(String refreshTokenValue) {

        
		Refresh_tokens token = refreshRepo1.findByToken(refreshTokenValue);

        if (token != null) {
            token.setRevoked(true);
            refreshRepo1.save(token);
        }
    }

}
