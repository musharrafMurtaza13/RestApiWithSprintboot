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

    public List<Userdto> findAll() {
        return data;
    }

    public Userdto findById(Long id) {
        return data.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public Userdto save(Userdto dto) {
        data.add(dto);
        return dto;
    }

    public Userdto update(Long id, Userdto dto) {
        Userdto existing = findById(id);
        data.remove(existing);
        data.add(dto);
        return dto;
    }

    public void deleteById(Long id) {
        Userdto existing = findById(id);
        data.remove(existing);
    }

}
