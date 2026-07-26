package com.StudentManagement.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "refresh_tokens")
public class Refresh_tokens {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

 
    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String token;
    private Boolean revoked;
    
    @Column(name = "expiry_date", nullable = false)
    private LocalDateTime expiryDate;
    
    
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public LocalDateTime getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDateTime expiryDate) {
		this.expiryDate = expiryDate;
	}

	

	public void setRevoked(boolean b) {
		this.revoked = b;
		
	}
	public Boolean getRevoked() {
		return revoked;
	}

    
}