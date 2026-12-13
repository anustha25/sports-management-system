package com.sports.service;


import com.sports.entity.User;
import com.sports.repository.UserRepository;

import org.springframework.stereotype.Service;



@Service
public class UserService {



    private final UserRepository repository;



    public UserService(UserRepository repository){

        this.repository=repository;

    }





    public User register(User user){



        if(user.getName()==null ||
                user.getName().trim().isEmpty()){

            throw new RuntimeException("Name is required");

        }



        if(user.getEmail()==null ||
                user.getEmail().trim().isEmpty()){

            throw new RuntimeException("Email is required");

        }




        if(user.getPassword()==null ||
                user.getPassword().trim().isEmpty()){

            throw new RuntimeException("Password is required");

        }




        if(user.getRole()==null ||
                user.getRole().trim().isEmpty()){

            throw new RuntimeException("Role is required");

        }




        if(repository.findByEmail(user.getEmail())!=null){

            throw new RuntimeException("Email already exists");

        }




        if(repository.findByName(user.getName())!=null){

            throw new RuntimeException("Name already exists");

        }



        return repository.save(user);



    }






    public User login(String email,String password){



        User user=
                repository.findByEmail(email);



        if(user!=null &&
                user.getPassword().equals(password)){


            return user;


        }


        return null;



    }



}