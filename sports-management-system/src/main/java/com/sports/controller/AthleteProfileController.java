package com.sports.controller;


import com.sports.entity.AthleteProfile;
import com.sports.entity.User;

import com.sports.repository.UserRepository;
import com.sports.service.AthleteProfileService;


import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/profile")
@CrossOrigin("*")
public class AthleteProfileController {



    private final AthleteProfileService service;

    private final UserRepository userRepository;



    public AthleteProfileController(
            AthleteProfileService service,
            UserRepository userRepository
    ){

        this.service = service;
        this.userRepository = userRepository;

    }




    // Save Profile

    @PostMapping
    public AthleteProfile saveProfile(
            @RequestBody AthleteProfile profile){


        User user = profile.getUser();


        if(user != null){


            User existingUser =
                    userRepository.findById(user.getId())
                            .orElse(null);



            profile.setUser(existingUser);


        }



        return service.saveProfile(profile);


    }





    // Get All Profiles

    @GetMapping
    public List<AthleteProfile> getProfiles(){


        return service.getAllProfiles();


    }






    // Get Profile By ID

    @GetMapping("/{id}")
    public AthleteProfile getProfile(
            @PathVariable Long id){


        return service.getProfileById(id);


    }





    // Get Profile By User ID

    @GetMapping("/user/{userId}")
    public AthleteProfile getUserProfile(
            @PathVariable Long userId){


        return service.getProfileByUserId(userId);


    }


}