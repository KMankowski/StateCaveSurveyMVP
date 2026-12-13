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
    Instant lastUpdated) {}
