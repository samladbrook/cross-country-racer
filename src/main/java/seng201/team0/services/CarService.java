package seng201.team0.services;

import seng201.team0.models.Car;

import java.util.List;

public class CarService {

    private List<Car> defaultCarsList;

    public CarService() {
        this.defaultCarsList = List.of(new Car("Porsche 911 GT3RS", "100", "Good", "Good", 100, 70),
                new Car("Ferrari 488 GTB", "90", "Good", "Good", 100, 60),
                new Car("McLaren 720S", "100", "Good", "Good", 100, 65),
                new Car("Aston Martin Valkyrie", "100", "Great", "Good", 100, 70),
                new Car("Rolls-Royce Wraith", "100", "Great", "Good", 100, 70),
                new Car("Lamborghini Aventador SVJ", "100", "Ok", "Good", 100, 70));
    }

    public List<Car> getDefaultCarsList() {
        return this.defaultCarsList;
    }

}
