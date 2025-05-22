package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.PartQuality;

import java.util.List;

public class CarService {

    private List<Car> defaultCarsList;

    public CarService() {
        this.defaultCarsList = List.of(new Car("Porsche 911 GT3RS", "250", 30, 200),
                new Car("Ferrari 488 GTB", "200", 80, 150),
                new Car("McLaren 720S", "180", 70, 120),
                new Car("Aston Martin Valkyrie", "120", 40, 70),
                new Car("Rolls-Royce Wraith", "60", 100, 50),
                new Car("Lamborghini Aventador SVJ", "100", 80, 40));
    }

    public List<Car> getDefaultCarsList() {
        return this.defaultCarsList;
    }



}
