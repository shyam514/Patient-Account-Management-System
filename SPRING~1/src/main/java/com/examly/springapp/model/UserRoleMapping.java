package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class UserRoleMapping {
    @Id
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserAccount user;
    
    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;
    public UserRoleMapping() {
    }
    public UserRoleMapping(int id, UserAccount user, Role role) {
        this.id = id;
        this.user = user;
        this.role = role;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public UserAccount getUser() {
        return user;
    }
    public void setUser(UserAccount user) {
        this.user = user;
    }
    public Role getRole() {
        return role;
    }
    public void setRole(Role role) {
        this.role = role;
    }

    
}
