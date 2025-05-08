//TEST
package seng201.team0;

import seng201.team0.gui.ScreenController;
import seng201.team0.models.Car;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Player;

import java.util.List;

public class CarManager {
    protected String name;
    private List<Car> carList;
    private final ScreenNavigator navigator;

    public CarManager(ScreenNavigator navigator) {
        this.navigator = navigator;
        navigator.launchSetupScreen(this);
    }

    public void onSteupComplete(List<Car> cars){
        this.name = name;
        carList = cars;
        navigator.launchMainScreen(this);
    }

    public String getName() {
        return name;
    }

    public List<Car> getCarList(){
        return carList;
    }
}
