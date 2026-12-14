package com.statecavesurvey.app.cave;

import java.time.Instant;

record CaveSummaryResponse(
    String externalId,
    String name,
    String descriptionPreview,
    Boolean isOpen,
    Integer horizontalLengthFeet,
    Integer verticalDepthFeet,
    Integer numberOfPits,
    Integer deepestPitLengthFeet,
    Instant firstSubmitted,
    Instant lastUpdated) {

  private static final int DESCRIPTION_PREVIEW_LENGTH = 100;

  static CaveSummaryResponse from(Cave cave) {
    return new CaveSummaryResponse(
        cave.getExternalId(),
        cave.getName(),
        toPreview(cave.getDescription()),
        cave.getIsOpen(),
        cave.getHorizontalLengthFeet(),
        cave.getVerticalDepthFeet(),
        cave.getNumberOfPits(),
        cave.getDeepestPitLengthFeet(),
        cave.getFirstSubmitted(),
        cave.getLastUpdated());
  }

  private static String toPreview(String description) {
    if (description == null || description.length() <= DESCRIPTION_PREVIEW_LENGTH) {
      return description;
    }
    return description.substring(0, DESCRIPTION_PREVIEW_LENGTH).stripTrailing() + "…";
  }
}
