package com.durga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.durga.entity.Customer;
import com.durga.repository.CustomerRepository;

@Service
public class CustomerService implements UserDetailsService{
	
	@Autowired
	private CustomerRepository cr;
	
	@Autowired
	private BCryptPasswordEncoder bpw;
	
	public Customer saveCustomer(Customer customer) {
		String pwd= bpw.encode( customer.getCpwd());
		customer.setCpwd(pwd);
		Customer cs=cr.save(customer);
		return cs;
		
	}

	@Override
	public UserDetails loadUserByUsername(String cemail) throws UsernameNotFoundException {
	    Customer customer = cr.findByCemail(cemail)
	            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + cemail));

	    return new User(
	            customer.getCemail(),
	            customer.getCpwd(),
	            List.of(new SimpleGrantedAuthority("ROLE_CUSTOMER")) // always use ROLE_ prefix
	    );
	}

	
	
	

}
