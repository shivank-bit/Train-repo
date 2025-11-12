package com.actual.Train.service;

import com.actual.Train.entity.Train;
import com.actual.Train.repo.TrainRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainService {
public TrainRepository trainRepository;

public TrainService(TrainRepository trainRepository){
    this.trainRepository = trainRepository;
}

public List<Train> getAllTrains(){
    return trainRepository.findAll();
}

public Train addTrain(Train train){
    return trainRepository.save(train);
}
}
