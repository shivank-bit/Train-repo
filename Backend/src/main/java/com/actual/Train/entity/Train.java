package com.actual.Train.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Train {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String trainName;
  private String trainNumber;


  @OneToMany(mappedBy = "train",cascade = CascadeType.ALL)
  @JsonManagedReference
  private List<TrainSchedule> trainSchedule;

  public Train(){

  }
    public Train(Long id, String trainName, String trainNumber, List<TrainSchedule> trainSchedule) {
        this.id = id;
        this.trainName = trainName;
        this.trainNumber = trainNumber;
        this.trainSchedule = trainSchedule;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }

    public List<TrainSchedule> getTrainSchedule() {
        return trainSchedule;
    }

    public void setTrainSchedule(List<TrainSchedule> trainSchedule) {
        this.trainSchedule = trainSchedule;
    }
}

// In Station.java
//@Entity
//public class Station {
//    // ... other fields like id, name, etc.
//
//    // This list holds all schedules that DEPART from this station.
//    // "mappedBy = "source"" tells JPA: "Look at the 'source' field
//    // in the TrainSchedule entity to find the join column details."
//    @OneToMany(mappedBy = "source")
//    private List<TrainSchedule> departingSchedules;
//
//    // This list holds all schedules that ARRIVE at this station.
//    @OneToMany(mappedBy = "destination")
//    private List<TrainSchedule> arrivingSchedules;
//
//    // Getters and setters...
//}
