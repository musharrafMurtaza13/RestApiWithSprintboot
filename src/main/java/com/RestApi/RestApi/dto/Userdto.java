package com.RestApi.RestApi.dto;

public class Userdto {
    private Long id;
    private String Name;
    private String email;

    public Userdto( Long id,String name, String email) {

        this.id = id;
        this.Name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
