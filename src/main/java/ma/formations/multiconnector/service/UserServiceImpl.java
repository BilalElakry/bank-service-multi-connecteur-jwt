package ma.formations.multiconnector.service;

import lombok.AllArgsConstructor;
import ma.formations.multiconnector.dao.PermissionRepository;
import ma.formations.multiconnector.dao.RoleRepository;
import ma.formations.multiconnector.dao.UserRepository;
import ma.formations.multiconnector.dtos.user.PermissionVo;
import ma.formations.multiconnector.dtos.user.RoleVo;
import ma.formations.multiconnector.dtos.user.UserVo;
import ma.formations.multiconnector.service.model.Permission;
import ma.formations.multiconnector.service.model.Role;
import ma.formations.multiconnector.service.model.User;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements IUserService, UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final PermissionRepository permissionRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found: " + username
                ));

        UserVo userVo = modelMapper.map(user, UserVo.class);

        List<RoleVo> permissions = new ArrayList<>();

        userVo.getAuthorities().forEach(
                roleVo -> roleVo.getAuthorities().forEach(
                        permission -> permissions.add(
                                RoleVo.builder()
                                        .authority(permission.getAuthority())
                                        .build()
                        )
                )
        );

        userVo.getAuthorities().addAll(permissions);

        return userVo;
    }

    @Override
    public void save(UserVo userVo) {

        User user = modelMapper.map(userVo, User.class);

        // Hachage du mot de passe
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        // Récupération des rôles existants
        user.setAuthorities(
                user.getAuthorities().stream()
                        .map(role -> roleRepository
                                .findByAuthority(role.getAuthority())
                                .orElseThrow())
                        .collect(Collectors.toList())
        );

        userRepository.save(user);
    }

    @Override
    public void save(RoleVo roleVo) {

        Role role = modelMapper.map(roleVo, Role.class);

        role.setAuthorities(
                role.getAuthorities().stream()
                        .map(permission -> permissionRepository
                                .findByAuthority(permission.getAuthority())
                                .orElseThrow())
                        .collect(Collectors.toList())
        );

        roleRepository.save(role);
    }

    @Override
    public void save(PermissionVo vo) {

        permissionRepository.save(
                modelMapper.map(vo, Permission.class)
        );
    }

    @Override
    public RoleVo getRoleByName(String authority) {

        return modelMapper.map(
                roleRepository.findByAuthority(authority).orElseThrow(),
                RoleVo.class
        );
    }

    @Override
    public PermissionVo getPermissionByName(String authority) {

        return modelMapper.map(
                permissionRepository.findByAuthority(authority).orElseThrow(),
                PermissionVo.class
        );
    }
}
