package com.sergi.mi_crm.model;

public enum RolNombre {
    ROLE_ADMIN,
    ROLE_USER,
    ROLE_MANAGER;

    public static RolNombre findByName(String name) {
        for (RolNombre role : RolNombre.values()) {
            if (role.name().equalsIgnoreCase(name)) {
                return role;
            }
        }
        return null;
    }
}
