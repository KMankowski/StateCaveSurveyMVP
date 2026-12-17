package com.statecavesurvey.app.cave;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.List;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "cave")
class Cave {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Integer id;

  @Column(name = "external_id", nullable = false)
  private String externalId;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "description", nullable = false)
  private String description;

  @Formula(
      """
      (CASE
         WHEN EXISTS (SELECT 1 FROM entrance e WHERE e.cave_id = id AND e.is_open = TRUE) THEN TRUE
         WHEN EXISTS (SELECT 1 FROM entrance e WHERE e.cave_id = id AND e.is_open IS NULL) THEN NULL
         ELSE FALSE
        END)
      """)
  private Boolean isOpen;

  @Column(name = "horizontal_length_feet")
  private Integer horizontalLengthFeet;

  @Column(name = "vertical_depth_feet")
  private Integer verticalDepthFeet;

  @Column(name = "number_of_pits")
  private Integer numberOfPits;

  @Column(name = "deepest_pit_length_feet")
  private Integer deepestPitLengthFeet;

  @CreationTimestamp
  @Column(name = "first_submitted", nullable = false, updatable = false)
  private Instant firstSubmitted;

  @UpdateTimestamp
  @Column(name = "last_updated", nullable = false)
  private Instant lastUpdated;

  @OneToMany
  @JoinColumn(name = "cave_id", nullable = false)
  @OrderBy("id")
  private List<Entrance> entrances;

  @OneToMany
  @JoinColumn(name = "cave_id", nullable = false)
  @OrderBy("id")
  private List<CavePhoto> photos;

  Integer getId() {
    return id;
  }

  void setId(Integer id) {
    this.id = id;
  }

  String getExternalId() {
    return externalId;
  }

  void setExternalId(String externalId) {
    this.externalId = externalId;
  }

  String getName() {
    return name;
  }

  void setName(String name) {
    this.name = name;
  }

  String getDescription() {
    return description;
  }

  void setDescription(String description) {
    this.description = description;
  }

  Boolean getIsOpen() {
    return isOpen;
  }

  Integer getHorizontalLengthFeet() {
    return horizontalLengthFeet;
  }

  void setHorizontalLengthFeet(Integer horizontalLengthFeet) {
    this.horizontalLengthFeet = horizontalLengthFeet;
  }

  Integer getVerticalDepthFeet() {
    return verticalDepthFeet;
  }

  void setVerticalDepthFeet(Integer verticalDepthFeet) {
    this.verticalDepthFeet = verticalDepthFeet;
  }

  Integer getNumberOfPits() {
    return numberOfPits;
  }

  void setNumberOfPits(Integer numberOfPits) {
    this.numberOfPits = numberOfPits;
  }

  Integer getDeepestPitLengthFeet() {
    return deepestPitLengthFeet;
  }

  void setDeepestPitLengthFeet(Integer deepestPitLengthFeet) {
    this.deepestPitLengthFeet = deepestPitLengthFeet;
  }

  Instant getFirstSubmitted() {
    return firstSubmitted;
  }

  void setFirstSubmitted(Instant firstSubmitted) {
    this.firstSubmitted = firstSubmitted;
  }

  Instant getLastUpdated() {
    return lastUpdated;
  }

  void setLastUpdated(Instant lastUpdated) {
    this.lastUpdated = lastUpdated;
  }

  List<Entrance> getEntrances() {
    return entrances;
  }

  List<CavePhoto> getPhotos() {
    return photos;
  }

  /* Hibernate proxies may extend this class? */
  protected Cave() {}
}
