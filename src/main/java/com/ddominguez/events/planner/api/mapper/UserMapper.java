package com.ddominguez.events.planner.api.mapper;

import com.ddominguez.events.planner.api.domain.Role;
import com.ddominguez.events.planner.api.domain.User;
import com.ddominguez.events.planner.api.dto.UserResponseDto;
import com.ddominguez.events.planner.api.exception.ResourceNotFoundException;
import com.ddominguez.events.planner.api.repository.RoleRepository;
import com.ddominguez.events.planner.api.security.dto.RegisterDto;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class UserMapper {

  @Autowired protected RoleRepository roleRepository;

  @Mapping(target = "password", ignore = true)
  @Mapping(target = "id", ignore = true)
  @Mapping(
      target = "roles",
      source = "registerDto.roles",
      qualifiedByName = "mapRolesStringsToRoles")
  @Mapping(target = "attendedEvents", ignore = true)
  public abstract User registerDtoToUser(RegisterDto registerDto);

  @Named("mapRolesStringsToRoles")
  public Set<Role> mapRolesStringsToRoles(Set<String> roles) {
    if (roles == null || roles.isEmpty()) {
      return roleRepository
          .findByName("ROLE_USER")
          .map(Collections::singleton)
          .orElseThrow(() -> new ResourceNotFoundException("Default role not found"));
    }

    return roles.stream()
        .map(
            roleName ->
                roleRepository
                    .findByName(roleName)
                    .orElseThrow(
                        () -> new ResourceNotFoundException("Role not found: " + roleName)))
        .collect(Collectors.toSet());
  }

  public abstract UserResponseDto userToUserResponseDto(User user);

  public abstract List<UserResponseDto> toUserResponseDtoList(List<User> users);
}
