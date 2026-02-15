package com.cjc.app.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cjc.app.entity.AuthRequest;
import com.cjc.app.entity.UserInfo;
import com.cjc.app.service.JwtService;
import com.cjc.app.service.UserInfoService;

@RestController
@RequestMapping(value = "/auth")
public class UserController {
   
	@Autowired
	private UserInfoService uiserv;
	
	@Autowired
	private JwtService jwtSerivce;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping(value = "/addNewUser")
	public String  addNewUser(@RequestBody UserInfo userInfo)
	{
		return uiserv.addUser(userInfo);
	}
	
	@PostMapping(value = "/login")
	public String authenticateAndGetToken(@RequestBody AuthRequest authRequest)
	{
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
		
		if(authentication.isAuthenticated()) {
			return jwtSerivce.generateToken(authRequest.getUsername());
		}
		else {
			throw new UsernameNotFoundException("Invalid User Credentials..!");
		}
	}
	
	@GetMapping(value = "/welcome")
	public String welcome()
	{
		return "Welcome To Complete Java Classes";
	}
	
	@GetMapping(value = "/user/userProfile")
	@PreAuthorize("hasAuthority('ROLE_USER')")
	public String userProfile()
	{
		return "Welcome To User Profile";
	}
	
	@GetMapping(value = "/admin/adminProfile")
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public String adminProfile()
	{
		return "Welcome To Admin Profile";
	}
	
	@GetMapping(value = "/contactUs")
	public String ContactUs()
	{
		
		return "ContactUs For Page Related Details..";
	}
	
	@GetMapping(value = "/aboutUs")
	public String aboutUsPage()
	{
		return "AboutUs Page Loaded..........";
	}
}
