package seng201.team0.services;

import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import seng201.team0.GameEngine;
import seng201.team0.models.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Handles the logic related to buying and selling parts in the game.
 */
public class PartShopService {

    private final GameEngine gameEngine;

    /**
     * Constructs a new CarShopService instance with a reference to the game engine.
     * @param gameEngine Game Engine
     */
    public PartShopService(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    /**
     * Method sets up all part logic
     * Gets parts from selected car and sets all checkboxes and labels
     * @param car selected car
     * @param partsMappedCheckbox map from PartType to a list of CheckBoxes
     * @param partsMappedOwnershipLabels map from PartType to a list of Labels
     * @param qualities list of PartQualities
     */
    public void setParts(Car car,
                         Map<PartType, List<CheckBox>> partsMappedCheckbox,
                         Map<PartType, List<Label>> partsMappedOwnershipLabels,
                         List<PartQuality> qualities) {

        boolean carIsOwned = gameEngine.getPlayer().getOwnedCarsList().contains(car);

        for (Map.Entry<PartType, List<Label>> entry : partsMappedOwnershipLabels.entrySet()) {
            List<CheckBox> checkBoxes = partsMappedCheckbox.get(entry.getKey());
            List<Label> partTypeLabels = entry.getValue();
            PartType partType = entry.getKey();

            for (int i = 0; i < qualities.size(); i++) {
                CheckBox checkBox = checkBoxes.get(i);
                PartQuality quality = qualities.get(i);
                Label partOwnershipLabel = partTypeLabels.get(i);

                checkBox.setDisable(!carIsOwned);
                checkBox.setSelected(false);

                displayCheckBox(quality, checkBox);
                displayPartOwnership(car, partType, quality, carIsOwned, partOwnershipLabel);

            }
        }
    }

    /**
     * Method updates the given checkboxes text and tooltip according to the part quality
     * If checkbox is of quality OK, then will be disabled as you cannot sell/buy it
     * @param quality the PartQuality to display
     * @param checkBox the CheckBox to display
     */
    public void displayCheckBox(PartQuality quality, CheckBox checkBox) {
        if (quality != PartQuality.OK) {
            checkBox.setText(quality.getName() + " ($" + quality.getPrice() + ")");
            checkBox.setTooltip(new Tooltip("+" + quality.getPerformanceBoost() + " Performance"));
        } else {
            checkBox.setText(quality.getName());
            checkBox.setDisable(true);
        }
    }

    /**
     * Updates the ownership label for a specific part type and quality for the selected car
     * @param car the car being checked
     * @param partType the type of part
     * @param quality the quality of the part
     * @param carIsOwned true if the player owns the car
     * @param partOwnershipLabel partOwnershipLabel
     */
    public void displayPartOwnership(Car car, PartType partType, PartQuality quality, boolean carIsOwned, Label partOwnershipLabel) {
        if (car.checkPartOwnership(car, partType, quality) != null && carIsOwned) {
            partOwnershipLabel.setText("Owned");
        } else {
            partOwnershipLabel.setText("");
        }
    }

    /**
     * Method handles the logic when the user clicks a part action button
     * Iterates over all part checkboxes, performs buy or sell actions on selected parts,
     * and collects the results of these actions.
     *
     * @param car the subject car
     * @param buyAction true if buying parts, false otherwise
     * @param partsMappedCheckbox map from PartType to lists of CheckBoxes
     * @param qualities list of PartQualities
     * @return list of PartActionResult values
     */
    public List<PartActionResult> onPartActionButtonClicked(Car car, Boolean buyAction,
                                                      Map<PartType, List<CheckBox>> partsMappedCheckbox,
                                                      List<PartQuality> qualities) {

        List<PartActionResult> resultList = new ArrayList<>();

        for (Map.Entry<PartType, List<CheckBox>> entry : partsMappedCheckbox.entrySet()) {
            List<CheckBox> checkBoxes = entry.getValue();
            PartType partType = entry.getKey();
            for (int i = 0; i < qualities.size(); i++) {
                CheckBox checkBox = checkBoxes.get(i);
                PartQuality partQuality = PartQuality.values()[i];
                if (checkBox.isSelected()) {
                    if (buyAction) {
                        resultList.add(buyPartChecks(car, partType, partQuality));
                    } else {
                        resultList.add(sellPartChecks(car, partType, partQuality));
                    }
                }
            }
        }
        return resultList;
    }

    /**
     * Method attempts to buy a part for a certain car
     * Checks if the part is already owned and if the player can afford it
     *
     * @param car the car to add the part to
     * @param partType the type of the part
     * @param partQuality the quality of the part
     * @return PartActionResult indicating success or failure reason
     */
    public PartActionResult buyPartChecks(Car car, PartType partType, PartQuality partQuality) {
        if (car.checkPartOwnership(car, partType, partQuality) == null) {
            if (gameEngine.getPlayer().canAfford(partQuality.getPrice())) {
                Part part = new Part(partType, partQuality);
                car.buyPart(part);
                gameEngine.getPlayer().updateBalance(-partQuality.getPrice());
                return PartActionResult.SUCCESS_BUY;
            } else {
                return PartActionResult.INSUFFICIENT_FUNDS;
            }
        }
        else {
            return PartActionResult.PART_OWNED;
        }
    }

    /**
     * Method attempts to buy a sell for a certain car
     * Checks if the part is owned
     *
     * @param car the car to remove the part from
     * @param partType the type of the part
     * @param partQuality the quality of the part
     * @return PartActionResult indicating success or failure reason
     */
    public PartActionResult sellPartChecks(Car car, PartType partType, PartQuality partQuality) {
        Part part = car.checkPartOwnership(car, partType, partQuality);
        if (part != null) {
            car.sellPart(part);
            gameEngine.getPlayer().updateBalance(partQuality.getPrice());
            return PartActionResult.SUCCESS_SELL;
        } else {
            return PartActionResult.PART_NOT_OWNED;
        }
    }

}
