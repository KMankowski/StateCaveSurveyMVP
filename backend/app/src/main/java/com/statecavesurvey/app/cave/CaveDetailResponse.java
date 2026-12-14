package com.statecavesurvey.app.cave;

import java.time.Instant;
import java.util.List;

record CaveDetailResponse(
    String externalId,
    String name,
    String description,
    Boolean isOpen,
    Integer horizontalLengthFeet,
    Integer verticalDepthFeet,
    Integer numberOfPits,
    Integer deepestPitLengthFeet,
    Instant firstSubmitted,
    Instant lastUpdated,
    List<EntranceResponse> entrances) {

  static CaveDetailResponse from(Cave cave) {
    return new CaveDetailResponse(
        cave.getExternalId(),
        cave.getName(),
        cave.getDescription(),
        cave.getIsOpen(),
        cave.getHorizontalLengthFeet(),
        cave.getVerticalDepthFeet(),
        cave.getNumberOfPits(),
        cave.getDeepestPitLengthFeet(),
        cave.getFirstSubmitted(),
        cave.getLastUpdated(),
        cave.getEntrances().stream().map(EntranceResponse::from).toList());
  }
}
