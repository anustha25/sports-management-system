package com.sports.entity;


import jakarta.persistence.*;


@Entity
@Table(name = "athlete_profile")
public class AthleteProfile {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;


    private int age;


    private String gender;


    private String phone;


    private String sport;


    private String category;


    private String position;


    private String experience;


    private String achievement;



    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;



    public AthleteProfile(){

    }



    public Long getId(){

        return id;

    }


    public void setId(Long id){

        this.id=id;

    }




    public String getName(){

        return name;

    }


    public void setName(String name){

        this.name=name;

    }




    public int getAge(){

        return age;

    }


    public void setAge(int age){

        this.age=age;

    }




    public String getGender(){

        return gender;

    }


    public void setGender(String gender){

        this.gender=gender;

    }




    public String getPhone(){

        return phone;

    }


    public void setPhone(String phone){

        this.phone=phone;

    }




    public String getSport(){

        return sport;

    }


    public void setSport(String sport){

        this.sport=sport;

    }




    public String getCategory(){

        return category;

    }


    public void setCategory(String category){

        this.category=category;

    }




    public String getPosition(){

        return position;

    }


    public void setPosition(String position){

        this.position=position;

    }




    public String getExperience(){

        return experience;

    }


    public void setExperience(String experience){

        this.experience=experience;

    }




    public String getAchievement(){

        return achievement;

    }


    public void setAchievement(String achievement){

        this.achievement=achievement;

    }




    public User getUser(){

        return user;

    }


    public void setUser(User user){

        this.user=user;

    }


}