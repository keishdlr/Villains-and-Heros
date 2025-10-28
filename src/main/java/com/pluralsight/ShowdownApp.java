package com.pluralsight;

public class ShowdownApp {

    public static void main(String[] args) {

        //create 2 super people
        SuperPerson eric =  new SuperPerson("Eric", 100);
        SuperPerson jazzyLi  = new SuperPerson("JazzyLi", 85);
        //create 2 super Villains
        SuperVillain Joker = new SuperVillain("Joker", 100);
        SuperVillain Enigma  = new SuperVillain("Enigma", 110);

        //print out the status of each SuperPerson
        System.out.println(eric.getStatus());
        System.out.println(jazzyLi.getStatus());
        System.out.println(Joker.getStatus());
        System.out.println(Enigma.getStatus());

        //deal some damage
        Joker.takeDamage(15);
        Enigma.takeDamage(5);
        eric.takeDamage(15);
        jazzyLi.takeDamage(5);

        if(eric.isAlive()){
            System.out.println("Eric Lives!");
        }else{
            System.out.println("Eric is dead as hell");
        }

        if(jazzyLi.isAlive()){
            System.out.println("JazzyLi Lives!");
        }else{
            System.out.println("JazzyLi is dead as hell");
        }
        if(Joker.isAlive()){
            System.out.println("Joker Lives!");
        }else{
            System.out.println("Joker is dead as hell");
        }

        if(Enigma.isAlive()){
            System.out.println("Enigma Lives!");
        }else{
            System.out.println("Enigma is dead as hell");
        }

        //make these SuperPeople fight each other
        eric.fight(Joker);
        jazzyLi.fight(Enigma);

        //create a SuperHero and SuperVillain from our class SuperHero that extends SuperPerson
        SuperHero myHero = new SuperHero("EricTheHero", 100, 25);
        SuperVillain myVillain = new SuperVillain("TheJoker",100,40);

        myHero.fight(Joker);

       //see what type of class eric is
        System.out.println("Eric is an instance of: " + eric.getClass());
        System.out.println("EricTheHero is an instance of " + myHero.getClass());
        System.out.println("TheJoker is an instance of " + myVillain.getClass());
        System.out.println("Enigma is an instance of " + myVillain.getClass());

        //test the fighting stuff
        SuperHero hero1 = new SuperHero("SuperDude!", 100, 15);
        SuperHero hero2 = new SuperHero("SuperGirl!", 115, 25);
        SuperVillain villain1 = new SuperVillain("The Joker", 100, 15);
        SuperVillain villain2 = new SuperVillain("Enigma", 115, 25);

        System.out.println("Before fighting " + hero1.getName() + " has " + hero1.getHealth() + " health");
        System.out.println("Before fighting " + hero2.getName() + " has " + hero2.getHealth() + " health");
        System.out.println("Before fighting " + villain1.getName() + " has " + villain1.getHealth() + " health");
        System.out.println("Before fighting " + villain2.getName() + " has " + villain2.getHealth() + " health");

        while (hero1.isAlive() && hero2.isAlive() && villain1.isAlive() && villain2.isAlive()){
            hero1.fight((villain1));
            hero2.fight(villain2);

        //print out some stats
        System.out.println("After fighting " + hero1.getName() + " has " + hero1.getHealth() + " health");
        System.out.println("After fighting " + hero2.getName() + " has " + hero2.getHealth() + " health");
        System.out.println("After fighting " + villain1.getName() + " has " + villain1.getHealth() + " health");
        System.out.println("After fighting " + villain2.getName() + " has " + villain2.getHealth() + " health");
        }
    }
}