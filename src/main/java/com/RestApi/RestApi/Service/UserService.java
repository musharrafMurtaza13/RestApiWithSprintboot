package com.RestApi.RestApi.Service;

import com.RestApi.RestApi.Repository.UserRepository;
import com.RestApi.RestApi.dto.Userdto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository _userRepo;

    public UserService(UserRepository _userRep) {
        this._userRepo = _userRep;
    }

    public List<Userdto> getAllUser(){
        return this._userRepo.allUser();
    }
}
