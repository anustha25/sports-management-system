package com.sports.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "athletes")
public class Athlete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private String sportName;

    private int age;

    private int experience;

    private String achievements;

    private String city;


    public Athlete() {
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getFullName() {
        return fullName;
    }


    public void setFullName(String fullName) {
        this.fullName = fullName;
    }


    public String getSportName() {
        return sportName;
    }


    public void setSportName(String sportName) {
        this.sportName = sportName;
    }


    public int getAge() {
        return age;
    }


    public void setAge(int age) {
        this.age = age;
    }


    public int getExperience() {
        return experience;
    }


    public void setExperience(int experience) {
        this.experience = experience;
    }


    public String getAchievements() {
        return achievements;
    }


    public void setAchievements(String achievements) {
        this.achievements = achievements;
    }


    public String getCity() {
        return city;
    }


    public void setCity(String city) {
        this.city = city;
    }
}