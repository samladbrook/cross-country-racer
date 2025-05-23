package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.PartQuality;

import java.util.List;

/**
 * class responsible for managing the default list of cars
 */
public class CarService {

    private List<Car> defaultCarsList;

    /**
     * Constructs the CarService and initializes a list of default car models with preset values
     */
    public CarService() {
        this.defaultCarsList = List.of(new Car("Porsche 911 GT3RS", "250", 30, 200, "Track-ready speed machine, aggressive styling"),
                new Car("Ferrari 488 GTB", "200", 80, 150, "Italian elegance with turbo power"),
                new Car("McLaren 720S", "180", 70, 120, "Lightweight, futuristic, absurdly fast"),
                new Car("Aston Martin Valkyrie", "120", 40, 70, "F1 tech in road form"),
                new Car("Rolls-Royce Wraith", "60", 100, 50, "Luxury cruiser, smooth and silent"),
                new Car("Lamborghini Aventador", "100", 80, 40, "Loud, bold, raging V12 beast"));
    }

    /**
     * get default cars
     * @return value
     */
    public List<Car> getDefaultCarsList() {
        return this.defaultCarsList;
    }

}
