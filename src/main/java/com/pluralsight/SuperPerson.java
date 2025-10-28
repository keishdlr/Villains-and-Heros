package com.pluralsight;

public class SuperPerson {

    //create properties
    protected String name;
    protected int health;
    protected int experiencePoints;

    //constructor
    public SuperPerson(String name, int health) {
        this.name = name;
        this.health = health;
    }
    public boolean isAlive(){
         if (this.health > 0){
             return true;
         }else{
         return false;
    }}

    //if we take damage health goes down
    public void takeDamage(int amountOfDamage){
        this.health -= amountOfDamage;
        if (this.health < 0){
            this.health = 0;
        }
    }

    public void fight(SuperPerson opponent){
        System.out.println(this.name + " is ready to fight " + opponent.getName());
    }

    public String getStatus(){
        return this.name + " has " + this.health + " health";
    }

    //getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getExperiencePoints() {
        return experiencePoints;
    }

    public void setExperiencePoints(int experiencePoints) {
        this.experiencePoints = experiencePoints;
    }
}
