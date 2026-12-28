package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.exceptions.InvalidAgeException;
import tn.esprit.gestionzoo.interfaces.Omnivore;

public class Terrestrial extends Animal implements Omnivore<Food> {

    private int nbrLegs;

    public Terrestrial(String family, String name, int age,
                       boolean isMammal, int nbrLegs)
            throws InvalidAgeException {
        super(family, name, age, isMammal);
        this.nbrLegs = nbrLegs;
    }

    @Override
    public void eatMeat(Food meat) {
        System.out.println(getName() + " eats meat: " + meat);
    }

    @Override
    public void eatPlant(Food plant) {
        System.out.println(getName() + " eats plants: " + plant);
    }

    @Override
    public void eatPlantAndMeet(Food food) {
        System.out.println(getName() + " eats plants and meat: " + food);
    }

    @Override
    public String toString() {
        return super.toString() + ", nbrLegs=" + nbrLegs;
    }
}