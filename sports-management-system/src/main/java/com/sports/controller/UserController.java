package com.sports.controller;


import com.sports.entity.User;
import com.sports.entity.AthleteProfile;

import com.sports.repository.AthleteProfileRepository;

import com.sports.service.UserService;


import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;



@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {



    private final UserService service;


    private final AthleteProfileRepository profileRepository;



    public UserController(
            UserService service,
            AthleteProfileRepository profileRepository){


        this.service=service;

        this.profileRepository=profileRepository;


    }




    @PostMapping("/register")
    public Object register(@RequestBody User user){


        try{


            return service.register(user);


        }
        catch(Exception e){


            return e.getMessage();


        }


    }






    @PostMapping("/login")
    public Map<String,Object> login(
            @RequestBody User user){



        Map<String,Object> response=
                new HashMap<>();



        User existing=
                service.login(
                        user.getEmail(),
                        user.getPassword()
                );



        if(existing==null){


            response.put(
                    "message",
                    "Invalid Email or Password"
            );


            return response;


        }




        response.put(
                "user",
                existing
        );




        AthleteProfile profile=
                profileRepository.findByUser(existing);




        if(profile==null){


            response.put(
                    "nextPage",
                    "add-profile.html"
            );


        }

        else{


            response.put(
                    "nextPage",
                    "dashboard.html"
            );


        }




        return response;



    }


}