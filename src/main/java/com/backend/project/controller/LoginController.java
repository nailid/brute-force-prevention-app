package com.backend.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backend.project.dto.LoginRequest;
import com.backend.project.dto.LoginResponse;
import com.backend.project.service.BruteForceService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class LoginController {
	@Autowired
	private BruteForceService service; 
	
	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest requestBody,
			HttpServletRequest request) {
		String ip = request.getRemoteAddr();
		
		if ("admin" .equals(requestBody.getUsername())
				&& "pass" .equals(requestBody.getPassword())) {
			service.loginSuccess(ip);
			return new LoginResponse("Login Success", true);
		}else {
			service.loginFailed(ip);
			return new LoginResponse("Invalid Credentials", false);
		}
	}
}
