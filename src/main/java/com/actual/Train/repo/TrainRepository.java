package com.actual.Train.repo;

import com.actual.Train.entity.Train;
import com.actual.Train.service.TrainService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainRepository extends JpaRepository<Train,Long> {

}
