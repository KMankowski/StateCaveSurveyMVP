package com.statecavesurvey.app.cave;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

interface CaveRepository extends JpaRepository<Cave, Integer> {
  Optional<Cave> findByExternalId(String externalId);
}
