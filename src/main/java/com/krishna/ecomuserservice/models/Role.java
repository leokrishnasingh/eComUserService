package com.krishna.ecomuserservice.models;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity(name = "roles")
@Data
public class Role extends BaseModel {
    private String roleName;
}
