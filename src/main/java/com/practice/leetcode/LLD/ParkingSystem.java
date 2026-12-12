package com.practice.leetcode.LLD;

import java.util.HashMap;

class ParkingSystem {
  private Integer big;
  private Integer medium;
  private Integer small;

  public ParkingSystem(int big, int medium, int small) {
    this.big = big;
    this.medium = medium;
    this.small = small;
  }

  public boolean addCar(int carType) {
    Integer vehicleType = switch (carType) {
      case 1 -> this.big;
      case 2 -> this.medium;
      default -> this.small;
    };
    if (vehicleType <= 0) {
      return false;
    } else {
      if (carType == 1) {
        this.big -= 1;
      } else if (carType == 2) {
        this.medium -= 1;
      } else {
        this.small -= 1;
      }
      return true;
    }
  }
}

/**
 * Your ParkingSystem object will be instantiated and called as such:
 * ParkingSystem obj = new ParkingSystem(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */