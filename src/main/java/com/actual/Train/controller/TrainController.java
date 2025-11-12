package com.actual.Train.controller;

import com.actual.Train.entity.Train;
import com.actual.Train.service.TrainService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trains")
@CrossOrigin
public class TrainController {
    public TrainService trainService;

    TrainController(TrainService trainService){
        this.trainService = trainService;
    }

    @GetMapping
    public List<Train> getAllTrain(){
        return trainService.getAllTrains();
    }

    public Train addTrain(@RequestBody Train train){
        return trainService.addTrain(train);
    }
}
