package com.security.project.model;

import java.util.Set;

public enum Role {
    ADMIN(Set.of(Permissions.READ_ONLY, Permissions.WRITE, Permissions.DELETE)),
    USER(Set.of(Permissions.READ_ONLY)),
    MANAGER(Set.of(Permissions.READ_ONLY,Permissions.WRITE)),
    EMPLOYEE(Set.of(Permissions.READ_ONLY,Permissions.WRITE));

    private final Set<Permissions> set;

    Role(Set<Permissions> permissions) {
        this.set = permissions;
    }

    public Set<Permissions> getPermissions() {
        return set;
    }
}
