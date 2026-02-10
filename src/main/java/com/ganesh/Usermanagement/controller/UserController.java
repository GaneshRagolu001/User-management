package com.ganesh.Usermanagement.controller;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ganesh.Usermanagement.dto.ChangePasswroddto;
import com.ganesh.Usermanagement.dto.Userdto;
import com.ganesh.Usermanagement.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping("/getuserbyusername/{username}")
	public ResponseEntity<Userdto> getUserbyusername(@PathVariable("username") String username) {

		return ResponseEntity.ok(userService.getUserbyusername(username));
	}

	@GetMapping("/getuserbyid/{id}")
	public ResponseEntity<Userdto> getUserbyId(@PathVariable("id") Long id) {

		return ResponseEntity.ok(userService.getUserbyId(id));
	}

	@GetMapping("/getallusers")
	public ResponseEntity<List<Userdto>> getAllUsers() {

		return ResponseEntity.ok(userService.getAllUsers());
	}

	@PutMapping("/changepassword/{id}")
	public ResponseEntity<Userdto> changepassword(@PathVariable Long id,
			@RequestBody ChangePasswroddto changePasswroddto) {

		return ResponseEntity.ok(userService.changepassword(id, changePasswroddto));
	}

	@PutMapping("/updateuser/{id}")
	public ResponseEntity<Userdto> updateUser(@PathVariable Long id, @RequestBody Userdto userdto) {

		return ResponseEntity.ok(userService.updateUser(id, userdto));
	}

	@DeleteMapping("/deleteuser/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);

		return ResponseEntity.ok().build();
	}
}
