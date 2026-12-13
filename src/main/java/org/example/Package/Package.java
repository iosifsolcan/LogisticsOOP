package org.example.Package;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public class Package {

  private String targetLocation;
  private int distance;
  private int value;
  private LocalDate deliveryDate;

  public Package(String targetLocation, int distance, int value, LocalDate deliveryDate) {
    this.targetLocation = targetLocation;
    this.distance = distance;
    this.value = value;
    this.deliveryDate = deliveryDate;
  }
}
