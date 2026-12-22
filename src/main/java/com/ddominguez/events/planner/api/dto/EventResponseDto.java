package com.ddominguez.events.planner.api.dto;

import com.ddominguez.events.planner.api.domain.Category;
import java.time.LocalDate;
import java.util.List;
import lombok.Data;

@Data
public class EventResponseDto {
  private Long id;
  private String name;
  private LocalDate date;
  private String location;
  private Category category;
  private List<SpeakerDto> speakerDtos;
}
