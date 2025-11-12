package com.actual.Train.config;

import com.actual.Train.entity.Station;
import com.actual.Train.entity.Train;
import com.actual.Train.entity.TrainSchedule;
import com.actual.Train.repo.StationRepository;
import com.actual.Train.repo.TrainRepository;
import com.actual.Train.repo.TrainScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private StationRepository stationRepository;

    @Autowired
    private TrainRepository trainRepository;

    @Autowired
    private TrainScheduleRepository trainScheduleRepository;

    @Override
    public void run(String... args) throws Exception {


        if (stationRepository.count()==0){
            System.out.println("Database Is Empty. Seeding initial Data...");

            Station delhi = new Station(null, "New Delhi", "NDLS");
            Station mumbai = new Station(null, "Mumbai Central", "CST");
            Station kolkata = new Station(null, "Howrah Junction", "HWH");
            Station chennai = new Station(null, "Chennai Central", "MAS");
            Station bengaluru = new Station(null, "Bengaluru City", "SBC");
            Station hyderabad = new Station(null, "Secunderabad Jn", "SC");
            Station pune = new Station(null, "Pune Junction", "PUNE");
            Station ahmedabad = new Station(null, "Ahmedabad Jn", "ADI");


            List<Station> stationList = List.of(delhi, mumbai, kolkata, chennai, bengaluru, hyderabad, pune, ahmedabad);
            stationRepository.saveAll(stationList);


            Train rajdhani = new Train(null, "Rajdhani Express", "12306", null);
            Train duronto = new Train(null, "Duronto Express", "12260", null);
            Train shatabdi = new Train(null, "Shatabdi Express", "12043", null);
            Train tejas = new Train(null, "Tejas Express", "22120", null);
            Train vandeBharat = new Train(null, "Vande Bharat", "20901", null);
            Train garibRath = new Train(null, "Garib Rath", "12910", null);

            List<Train> trainList = List.of(rajdhani, duronto, shatabdi, tejas, vandeBharat, garibRath);
            trainRepository.saveAll(trainList);


            TrainSchedule sc1 = new TrainSchedule(null, rajdhani, delhi, kolkata, "17:00", "10:05");
            TrainSchedule sc2 = new TrainSchedule(null, duronto, kolkata, mumbai, "05:45", "06:15");
            TrainSchedule sc3 = new TrainSchedule(null, shatabdi, delhi, ahmedabad, "06:10", "13:30");
            TrainSchedule sc4 = new TrainSchedule(null, vandeBharat, mumbai, ahmedabad, "06:00", "11:25");
            TrainSchedule sc5 = new TrainSchedule(null, tejas, chennai, bengaluru, "14:25", "20:30");
            TrainSchedule sc6 = new TrainSchedule(null, garibRath, delhi, mumbai, "20:40", "13:55");
            TrainSchedule sc7 = new TrainSchedule(null, rajdhani, mumbai, delhi, "17:15", "09:55");
            TrainSchedule sc8 = new TrainSchedule(null, duronto, pune, ahmedabad, "22:25", "07:55");
            TrainSchedule sc9 = new TrainSchedule(null, shatabdi, chennai, hyderabad, "07:10", "15:45");
            TrainSchedule sc10 = new TrainSchedule(null, vandeBharat, delhi, bengaluru, "05:50", "23:50");

            trainScheduleRepository.saveAll(List.of(sc1, sc2, sc3, sc4, sc5, sc6, sc7, sc8, sc9, sc10));
            System.out.println("...Data seeding complete");
        }
        else {
            System.out.println("Database already contains data. Skipping data seeding.");
        }

    }
}
