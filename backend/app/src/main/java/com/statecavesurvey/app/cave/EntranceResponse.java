package com.statecavesurvey.app.cave;

record EntranceResponse(double latitude, double longitude, Boolean isOpen) {
  static EntranceResponse from(Entrance entrance) {
    return new EntranceResponse(
        entrance.getLatitude(), entrance.getLongitude(), entrance.getIsOpen());
  }
}
