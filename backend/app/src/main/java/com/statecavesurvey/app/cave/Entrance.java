package com.statecavesurvey.app.cave;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;

@Entity
@Table(name = "entrance")
class Entrance {

  /* SRID must match the location column in schema.sql */
  private static final int SRID = 4326;

  private static final GeometryFactory GEOMETRY_FACTORY =
      new GeometryFactory(new PrecisionModel(), SRID);

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Integer id;

  @Column(name = "location", nullable = false)
  private Point location;

  @Column(name = "is_open")
  private Boolean isOpen;

  Integer getId() {
    return id;
  }

  void setId(Integer id) {
    this.id = id;
  }

  double getLatitude() {
    return location.getY();
  }

  double getLongitude() {
    return location.getX();
  }

  void setLocation(double latitude, double longitude) {
    this.location = GEOMETRY_FACTORY.createPoint(new Coordinate(longitude, latitude));
  }

  Boolean getIsOpen() {
    return isOpen;
  }

  void setIsOpen(Boolean isOpen) {
    this.isOpen = isOpen;
  }

  /* Hibernate proxies may extend this class? */
  protected Entrance() {}
}
