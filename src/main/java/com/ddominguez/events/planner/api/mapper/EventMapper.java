package com.ddominguez.events.planner.api.mapper;

import com.ddominguez.events.planner.api.domain.Event;
import com.ddominguez.events.planner.api.dto.EventRequestDto;
import com.ddominguez.events.planner.api.dto.EventResponseDto;
import com.ddominguez.events.planner.api.dto.EventSummaryDto;
import com.ddominguez.events.planner.api.dto.EventUpdateRequestDto;
import java.util.List;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface EventMapper {
  List<EventResponseDto> toEventResponseDtoList(List<Event> events);

  @Mapping(target = "category", ignore = true)
  @Mapping(target = "speakers", ignore = true)
  @Mapping(target = "attendedUsers", ignore = true)
  Event toEntity(EventRequestDto eventRequestDto);

  EventResponseDto toResponseDto(Event event);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "category", ignore = true)
  @Mapping(target = "speakers", ignore = true)
  @Mapping(target = "attendedUsers", ignore = true)
  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void updateEventFromDto(EventUpdateRequestDto requestDto, @MappingTarget Event event);

  EventSummaryDto toSummaryDto(Event event);

  List<EventSummaryDto> toSummaryDtoList(List<Event> events);
}
