package com.StudentManagement.dto;

import com.StudentManagement.enums.Role;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class LoginResponse {

	private String token;
	private String email;
    private Role role;
    private String message;
    private String refreshToken;
	
	
    public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
    public String getRefreshToken() {
		return refreshToken;
	}
	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}
	
    
    public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
}
