package com.ddominguez.events.planner.api.mapper;

import com.ddominguez.events.planner.api.domain.Category;
import com.ddominguez.events.planner.api.dto.CategoryDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
  CategoryDto toDto(Category category);

  Category toEntity(CategoryDto categoryDto);
}
