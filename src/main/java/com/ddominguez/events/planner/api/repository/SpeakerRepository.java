package com.ddominguez.events.planner.api.repository;

import com.ddominguez.events.planner.api.domain.Speaker;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeakerRepository extends JpaRepository<Speaker, Long> {

  Optional<Speaker> findByEmail(String email);

  boolean existsByEmail(String email);
}
