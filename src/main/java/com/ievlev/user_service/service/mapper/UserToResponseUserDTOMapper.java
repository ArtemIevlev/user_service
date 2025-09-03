package com.ievlev.user_service.service.mapper;

import com.ievlev.user_service.dto.ResponseUserDTO;
import com.ievlev.user_service.entity.Role;
import com.ievlev.user_service.entity.RoleType;
import com.ievlev.user_service.entity.User;
import org.mapstruct.*;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING
        ,unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface UserToResponseUserDTOMapper {

    @Mapping(target = "password",ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "roles", source = "roles", qualifiedByName = "stringToRoles")
    User responceUserDTOToUser(ResponseUserDTO responseUserDTO);

    @Mapping(target = "roles", source = "roles", qualifiedByName = "roleToString")
    ResponseUserDTO userToResponseUserDTO(User user);

    @Named("stringToRoles")
    default Set<Role> rolesToUserRoles(Set<String> roles) {
        return roles.stream()
                .map(role -> new Role(RoleType.valueOf(role.toUpperCase())))
                .collect(Collectors.toSet());
    }
    @Named("roleToString")
    default Set<String> rolesToString(Set<Role> roles){
        return roles.stream()
                .map(role -> role.getName().toString())
                .collect(Collectors.toSet());
    }
}
