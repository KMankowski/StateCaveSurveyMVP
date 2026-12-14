package com.statecavesurvey.app.cave;

import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

interface CaveRepository extends JpaRepository<Cave, Integer> {

  /*
   * Hibernate will perform a select * where externalId = ?, and @EntityGraph
   * will get Hibernate to join/grab the entrances on that one single query.
   * "entrances" and "externalId" (from method name) must match field in Cave
   */
  @EntityGraph(attributePaths = "entrances")
  Optional<Cave> findByExternalId(String externalId);
}
