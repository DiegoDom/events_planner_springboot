package com.ddominguez.events.planner.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SpeakerDto {
  private Long id;
  private String name;
  private String email;
  private String bio;
}
