package com.sports.repository;


import com.sports.entity.AthleteProfile;
import com.sports.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AthleteProfileRepository
        extends JpaRepository<AthleteProfile, Long> {


    AthleteProfile findByUser(User user);


    AthleteProfile findByUserId(Long userId);


}