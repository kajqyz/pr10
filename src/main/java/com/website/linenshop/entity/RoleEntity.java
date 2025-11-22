package com.website.linenshop.entity;

import com.website.linenshop.model.RoleModel;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "roles", uniqueConstraints = {
        @UniqueConstraint(columnNames = "name")
})
public class RoleEntity extends RoleModel implements GrantedAuthority {

    public RoleEntity() {
        super();
    }

    public RoleEntity(int id, String characterTitle) {
        super(id, characterTitle);
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Override
    public int getId() {
        return super.getId();
    }

    @Column(name = "name", nullable = false, length = 50, unique = true)
    @Override
    public String getCharacterTitle() {
        return super.getCharacterTitle();
    }

    @Override
    @Transient
    public String getAuthority() {
        return getCharacterTitle();
    }
}
