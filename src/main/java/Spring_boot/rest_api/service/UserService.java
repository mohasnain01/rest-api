package Spring_boot.rest_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Spring_boot.rest_api.entity.User;
import Spring_boot.rest_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class UserService {
	
	private final  UserRepository userRepository;
	
	public User saveUser(User user) {
		return userRepository.save(user);
	}

	public List<User> getUser() {
		
		return userRepository.findAll();
	}

	public User saveUser( Integer id, User user) {
		User oldUser = userRepository.findById(id).orElseThrow(null);
		if(oldUser != null) {
			oldUser.setName(user.getName());
			oldUser.setEmail(user.getEmail());
			return userRepository.save(oldUser);
		}
		return null;
	
	}

	public User getUserById(Integer id) {
		
		return userRepository.findById(id).orElseThrow(null);
	}

	public void deleteUser(Integer id) {
		userRepository.deleteById(id);
	}
	
	
}
