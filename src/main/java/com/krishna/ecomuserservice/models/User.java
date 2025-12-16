package com.krishna.ecomuserservice.models;

import com.krishna.ecomuserservice.dtos.UserDto;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;

import java.util.List;

@Entity(name = "users")
@Data
public class User extends BaseModel {
    private String email;
    private String firstName;
    private String lastName;
    private String password;

    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "userId"),
            inverseJoinColumns = @JoinColumn(name = "roleId")
    )
    @ManyToMany
    private List<Role> roles;

    public static User from(UserDto userDto) {
        User u = new User();
        u.setEmail(userDto.getEmail());
        u.setFirstName(userDto.getFirstName());
        u.setLastName(userDto.getLastName());
        u.setPassword(userDto.getPassword());
        return u;
    }
}
