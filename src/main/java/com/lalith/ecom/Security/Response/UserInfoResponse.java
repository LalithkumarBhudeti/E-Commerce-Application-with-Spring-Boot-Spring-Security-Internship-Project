package com.lalith.ecom.Security.Response;

import java.util.List;

public class UserInfoResponse {
    private Long Id;
    private String JWTtoken;

    private String username;
    private List<String> roles;

    public UserInfoResponse(Long Id,String username, String JWTtoken, List<String> roles) {
        this.Id = Id;
        this.username = username;
        this.JWTtoken = JWTtoken;
        this.roles = roles;
    }

    public UserInfoResponse(Long id, String username, List<String> roles) {
        this.Id = Id;
        this.username = username;
        this.roles = roles;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getJWTtoken() {
        return JWTtoken;
    }

    public void setJWTtoken(String JWTtoken) {
        this.JWTtoken = JWTtoken;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
