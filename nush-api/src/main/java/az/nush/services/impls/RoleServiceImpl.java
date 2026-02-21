package az.nush.services.impls;


import az.nush.models.Role;
import az.nush.repositories.RoleRepository;
import az.nush.services.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public Role getRoleByName(String roleName) {
        Role role =roleRepository.findByName(roleName).orElseThrow();
        return role;
    }
}