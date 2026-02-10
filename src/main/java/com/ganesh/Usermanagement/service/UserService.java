package com.ganesh.Usermanagement.service;

import com.ganesh.Usermanagement.dto.ChangePasswroddto;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ganesh.Usermanagement.dto.Userdto;
import com.ganesh.Usermanagement.entity.User;
import com.ganesh.Usermanagement.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public Userdto getUserbyusername(String username) {
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("user not found by " + username));

		return convertusertodto(user);
	}
	
	public Userdto convertusertodto(User user) {
		Userdto userdto = new Userdto();
		userdto.setId(user.getId());
		userdto.setUsername(user.getUsername());
		userdto.setEmail(user.getEmail());

		return userdto;
	}

	public Userdto getUserbyId(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("user not found by " + id));

		return convertusertodto(user);
	}

	public List<Userdto> getAllUsers() {
		List<User> users = userRepository.findAll();

		return users.stream()
				.map(this :: convertusertodto)
				.collect(Collectors.toList());
	}

	public Userdto changepassword(Long id, ChangePasswroddto changePasswroddto) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("user not found by " + id));

		if(!passwordEncoder.matches(user.getPassword(),changePasswroddto.getCurrentpassword())){
			throw new RuntimeException("password doesnt matched...!");
		}
		if(!(changePasswroddto.getNewpasswrod().equals(changePasswroddto.getConfirmpasswrod()))){
			throw new RuntimeException("new password and confirm password doesnt matched...!");
		}

		user.setPassword(passwordEncoder.encode(changePasswroddto.getConfirmpasswrod()));
		User saveduser = userRepository.save(user);
		return convertusertodto(saveduser);
	}

	public Userdto updateUser(Long id, Userdto userdto) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("user not found by " + id));

		user.setUsername(userdto.getUsername());
		user.setEmail(userdto.getEmail());
		User saveduser = userRepository.save(user);

		return convertusertodto(saveduser);
	}

	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}
}
