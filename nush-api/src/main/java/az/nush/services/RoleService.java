package az.nush.services;

import az.nush.models.Role;

public interface RoleService {
    Role getRoleByName(String roleName);
}