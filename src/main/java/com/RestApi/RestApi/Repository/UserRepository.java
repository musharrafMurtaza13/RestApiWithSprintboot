package com.RestApi.RestApi.Repository;

import com.RestApi.RestApi.dto.Userdto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    List<Userdto> data = new ArrayList<>();

    public UserRepository() {
        data.add(new Userdto(1L, "mushi", "mushi@gmail.com"));
        data.add(new Userdto(2L, "mushi2", "mushi2@gmail.com"));
        data.add(new Userdto(3L, "mushi3", "mushi3@gmail.com"));
    }

    public List<Userdto> allUser(){
       return this.data;
    }

}
