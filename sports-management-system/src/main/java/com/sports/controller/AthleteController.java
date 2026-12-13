package com.sports.controller;

import com.sports.entity.Athlete;
import com.sports.service.AthleteService;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/athletes")
@CrossOrigin
public class AthleteController {


    private final AthleteService athleteService;


    public AthleteController(AthleteService athleteService) {

        this.athleteService = athleteService;

    }


    @PostMapping("/add")
    public Athlete addAthlete(@RequestBody Athlete athlete) {

        return athleteService.saveAthlete(athlete);

    }


    @GetMapping
    public List<Athlete> getAllAthletes() {

        return athleteService.getAllAthletes();

    }


    @GetMapping("/{id}")
    public Athlete getById(@PathVariable Long id) {

        return athleteService.getAthleteById(id);

    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        athleteService.deleteAthlete(id);

        return "Athlete deleted successfully";

    }

}