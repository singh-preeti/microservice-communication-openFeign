package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.model.Contact;
import com.user.model.User;
import com.user.service.ContactServiceFeignClient;
import com.user.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;
	
	@Autowired
    private ContactServiceFeignClient contactClient;
	
	@GetMapping("/{userId}")
	public User getUser(@PathVariable Long userId)
	{
		User user = new User(userId, "Preety", "Java Developer");
        List<Contact> contacts = contactClient.getContactsByUserId(userId);
        user.setContact(contacts);
        return user;
	}

}
