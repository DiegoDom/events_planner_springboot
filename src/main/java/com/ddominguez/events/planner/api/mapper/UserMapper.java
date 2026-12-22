package com.ddominguez.events.planner.api.mapper;

import com.ddominguez.events.planner.api.domain.User;
import com.ddominguez.events.planner.api.dto.RegisterDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
  @Mapping(target = "password", ignore = true)
  @Mapping(target = "id", ignore = true)
  User registerDtoToUser(RegisterDto registerDto);
}
