package com.RestApi.RestApi.Service;

import com.RestApi.RestApi.Repository.UserRepository;
import com.RestApi.RestApi.dto.Userdto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Userdto> getAllUser() {
        return userRepository.findAll();
    }

    public Userdto getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Userdto createUser(Userdto dto) {
        return userRepository.save(dto);
    }

    public Userdto updateUser(Long id, Userdto dto) {
        return userRepository.update(id, dto);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
