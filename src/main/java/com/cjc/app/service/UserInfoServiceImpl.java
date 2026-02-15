package com.cjc.app.service;

import java.util.HashSet;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.cjc.app.dao.UserInfoRepository;
import com.cjc.app.entity.UserInfo;


@Service
public class UserInfoServiceImpl implements UserInfoService, UserDetailsService{
  
	@Autowired
	private UserInfoRepository uirepo;
	
	@Autowired
	private PasswordEncoder encoder;

	@Override
	public String addUser(UserInfo userInfo) {
		
		userInfo.setPassword(encoder.encode(userInfo.getPassword()));
		
		uirepo.save(userInfo);
		
		return "UserInfo Saved SuccessFully";
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		UserInfo userInfo = uirepo.findByEmail(username).get();
		
		GrantedAuthority ga = new SimpleGrantedAuthority("ROLE_" + userInfo.getRoles().toUpperCase());
		
		Set<GrantedAuthority> authorities = new HashSet<GrantedAuthority>();
		
		authorities.add(ga);
		
		return new org.springframework.security.core.userdetails.User(username, userInfo.getPassword(), authorities);   
	} 
}
