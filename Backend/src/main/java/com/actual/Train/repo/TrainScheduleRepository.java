package com.actual.Train.repo;

import com.actual.Train.entity.TrainSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainScheduleRepository extends JpaRepository<TrainSchedule,Long> {

    List<TrainSchedule> findBySource_StationCodeAndDestination_StationCode(String sourceCode, String destinationCode);
    // 2.we have to write this only and jpa make the query
    List<TrainSchedule> findBySource_StationNameAndDestination_StationName(String sourceName, String destinationName);
    // 3.we have to write this only and jpa make the query
}
