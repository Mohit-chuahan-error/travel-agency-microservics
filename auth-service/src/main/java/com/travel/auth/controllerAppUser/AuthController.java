package com.travel.auth.controllerAppUser;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travel.auth.DTO.RegisterRequest;
import com.travel.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	AuthService authService;
	
	 @PostMapping("/register")
	    public String register(@RequestBody RegisterRequest request) {
	        return authService.register(request);
	    }

}
