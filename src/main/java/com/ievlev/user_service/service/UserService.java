package com.ievlev.user_service.service;

import com.ievlev.user_service.dto.RegistrationRequestDTO;
import com.ievlev.user_service.dto.ResponseUserDTO;
import com.ievlev.user_service.entity.Role;
import com.ievlev.user_service.entity.RoleType;
import com.ievlev.user_service.entity.User;
import com.ievlev.user_service.exceptions.RoleDuesNotExistException;
import com.ievlev.user_service.repository.RoleRepository;
import com.ievlev.user_service.repository.UserRepository;
import com.ievlev.user_service.security.CustomUserDetails;
import com.ievlev.user_service.service.mapper.UserRegisterRequestDTOMapper;
import com.ievlev.user_service.service.mapper.UserToResponseUserDTOMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final UserRegisterRequestDTOMapper requestMapper;

    private final UserToResponseUserDTOMapper responseMapper;


    public void registerUser(RegistrationRequestDTO requestDTO){
        Set<String> roles = requestDTO.getRoles();
        User user = requestMapper.userRegisterRequestDTOToUser(requestDTO);
        user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));
        assignRolesToUser(user, roles);
        userRepository.save(user);
    }
    private void assignRolesToUser(User user, Set<String> roles){
        Set<Role> rolesUser = new HashSet<>();
        for(String roleString : roles){
            Role role = roleRepository
                    .findByName(RoleType.valueOf(roleString))
                    .orElseThrow(()-> new RoleDuesNotExistException(roleString));
            rolesUser.add(role);
        }
        user.setRoles(rolesUser);

    }
    public ResponseUserDTO findUserByDetails(CustomUserDetails userDetails){
        Optional<User> byEmail = userRepository.findByEmail(userDetails.getUsername());
        User user = byEmail.orElseThrow(()-> new UsernameNotFoundException(userDetails.getUsername()));
        return responseMapper.userToResponseUserDTO(user);

    }
}
