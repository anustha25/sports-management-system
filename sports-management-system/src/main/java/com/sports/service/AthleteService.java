package com.sports.service;

import com.sports.entity.Athlete;
import com.sports.repository.AthleteRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AthleteService {


    private final AthleteRepository athleteRepository;


    public AthleteService(AthleteRepository athleteRepository) {

        this.athleteRepository = athleteRepository;

    }


    public Athlete saveAthlete(Athlete athlete) {

        return athleteRepository.save(athlete);

    }


    public List<Athlete> getAllAthletes() {

        return athleteRepository.findAll();

    }


    public Athlete getAthleteById(Long id){

        return athleteRepository.findById(id).orElse(null);

    }


    public void deleteAthlete(Long id){

        athleteRepository.deleteById(id);

    }

}