package com.actual.Train.service;

import com.actual.Train.entity.TrainSchedule;
import com.actual.Train.repo.TrainScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainSearchService {

   public TrainScheduleRepository trainScheduleRepository;

  public  TrainSearchService(TrainScheduleRepository trainScheduleRepository){
      this.trainScheduleRepository = trainScheduleRepository;// here trainScheduleRepo because we are returning schedule only
  }

public List<TrainSchedule> findTrainByStationCode(String sourceCode,String destinationCode){
return trainScheduleRepository.findBySource_StationCodeAndDestination_StationCode(sourceCode,destinationCode);// 1.first here write then in reposcheduleRepo
}

    public List<TrainSchedule> findTrainByDestinationName(String sourceName, String destinationName) {
      return trainScheduleRepository.findBySource_StationNameAndDestination_StationName(sourceName,destinationName);

    }
}
