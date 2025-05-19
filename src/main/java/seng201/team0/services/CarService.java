package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.PartQuality;

import java.util.List;

public class CarService {

    private List<Car> defaultCarsList;

    public CarService() {
        this.defaultCarsList = List.of(new Car("Porsche 911 GT3RS", "250", 100, 200),
                new Car("Ferrari 488 GTB", "200", 100, 150),
                new Car("McLaren 720S", "180", 100, 120),
                new Car("Aston Martin Valkyrie", "120", 100, 70),
                new Car("Rolls-Royce Wraith", "60", 100, 50),
                new Car("Lamborghini Aventador SVJ", "100", 100, 40));
    }

    public List<Car> getDefaultCarsList() {
        return this.defaultCarsList;
    }



}
