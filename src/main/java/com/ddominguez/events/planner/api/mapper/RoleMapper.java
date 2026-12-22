package com.ddominguez.events.planner.api.mapper;

import com.ddominguez.events.planner.api.domain.Role;
import com.ddominguez.events.planner.api.dto.RoleDto;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
  RoleDto toDto(Role role);

  Role toEntity(RoleDto roleDto);

  List<RoleDto> toDtoList(List<Role> roles);
}
