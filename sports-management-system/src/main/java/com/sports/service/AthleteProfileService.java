package com.sports.service;


import com.sports.entity.AthleteProfile;
import com.sports.repository.AthleteProfileRepository;

import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class AthleteProfileService {


    private final AthleteProfileRepository repository;



    public AthleteProfileService(AthleteProfileRepository repository){

        this.repository = repository;

    }



    // Save Profile

    public AthleteProfile saveProfile(AthleteProfile profile){

        return repository.save(profile);

    }




    // Get All Profiles

    public List<AthleteProfile> getAllProfiles(){

        return repository.findAll();

    }





    // Get Profile By ID

    public AthleteProfile getProfileById(Long id){

        return repository.findById(id).orElse(null);

    }





    // Get Profile By User ID

    public AthleteProfile getProfileByUserId(Long userId){

        return repository.findByUserId(userId);

    }


}