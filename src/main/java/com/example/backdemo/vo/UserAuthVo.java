package com.example.backdemo.vo;

import java.util.List;

public class UserAuthVo {
    private List<String> roles;
    private List<String> permissions;

    public UserAuthVo() {
    }

    public UserAuthVo(List<String> roles, List<String> permissions) {
        this.roles = roles;
        this.permissions = permissions;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public List<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<String> permissions) {
        this.permissions = permissions;
    }
}
