package Spring_boot.rest_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Spring_boot.rest_api.entity.User;
import Spring_boot.rest_api.service.UserService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;

	@PostMapping("/save")
	public User saveUser(@RequestBody User user) {
		return userService.saveUser(user);
	}

	@GetMapping("/get")
	public List<User> getUser() {
		return userService.getUser();
	}

	@PutMapping("/update")
	public User upDateUser(@RequestBody User user) {
		return userService.saveUser(user);
	}

	@GetMapping("/get/{id}")
	public User getByUserId(@PathVariable Integer id) {
		return userService.getUserById(id);

	}

	@DeleteMapping("/delete/{id}")
	public String deeteUser(@PathVariable Integer id) {
		userService.deleteUser(id);
		return "User Deleted Successfully";
	}
}
