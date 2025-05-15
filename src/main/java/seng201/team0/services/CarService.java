package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.PartQuality;

import java.util.List;

public class CarService {

    private List<Car> defaultCarsList;

    public CarService() {
        this.defaultCarsList = List.of(new Car("Porsche 911 GT3RS", "100", 100, 70),
                new Car("Ferrari 488 GTB", "90", 100, 60),
                new Car("McLaren 720S", "100", 100, 65),
                new Car("Aston Martin Valkyrie", "100", 100, 70),
                new Car("Rolls-Royce Wraith", "100", 100, 70),
                new Car("Lamborghini Aventador SVJ", "100", 100, 70));
    }

    public List<Car> getDefaultCarsList() {
        return this.defaultCarsList;
    }

}
