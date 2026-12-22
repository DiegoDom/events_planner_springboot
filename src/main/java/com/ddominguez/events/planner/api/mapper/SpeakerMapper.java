package com.ddominguez.events.planner.api.mapper;

import com.ddominguez.events.planner.api.domain.Speaker;
import com.ddominguez.events.planner.api.dto.SpeakerDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SpeakerMapper {
  SpeakerDto toDto(Speaker speaker);

  Speaker toEntity(SpeakerDto speakerDto);
}
