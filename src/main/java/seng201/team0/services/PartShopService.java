package seng201.team0.services;

import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import seng201.team0.GameEngine;
import seng201.team0.models.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PartShopService {

    private final GameEngine gameEngine;

    public PartShopService(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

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

    public void displayCheckBox(PartQuality quality, CheckBox checkBox) {
        if (quality != PartQuality.OK) {
            checkBox.setText(quality.getName() + " ($" + quality.getPrice() + ")");
            checkBox.setTooltip(new Tooltip("+" + quality.getPerformanceBoost() + " Performance"));
        } else {
            checkBox.setText(quality.getName());
            checkBox.setDisable(true);
        }
    }

    public void displayPartOwnership(Car car, PartType partType, PartQuality quality, boolean carIsOwned, Label partOwnershipLabel) {
        if (car.checkPartOwnership(car, partType, quality) != null && carIsOwned) {
            partOwnershipLabel.setText("Owned");
        } else {
            partOwnershipLabel.setText("");
        }
    }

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

    public PartActionResult buyPartChecks(Car car, PartType partType, PartQuality partQuality) {
        if (car.checkPartOwnership(car, partType, partQuality) == null) {
            if (gameEngine.getPlayer().canAfford(partQuality.getPrice())) {
                Part part = new Part(partType, partQuality);
                car.buyPart(part);
                gameEngine.getPlayer().updateBalance(-partQuality.getPrice());
                return PartActionResult.SUCCESS_BUY;
//                updateMenuBar(gameEngine, nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
            } else {
//                partsErrorLabel.setText("Insufficient funds!");
                return PartActionResult.INSUFFICIENT_FUNDS;
            }
        }
        else {
//            partsErrorLabel.setText(partType.getPartName() + " " + partQuality.getName() + " quality is already owned");
            return PartActionResult.PART_OWNED;
        }
    }

    public PartActionResult sellPartChecks(Car car, PartType partType, PartQuality partQuality) {
        Part part = car.checkPartOwnership(car, partType, partQuality);
        if (part != null) {
            car.sellPart(part);
            gameEngine.getPlayer().updateBalance(partQuality.getPrice());
            return PartActionResult.SUCCESS_SELL;
//            updateMenuBar(gameEngine, nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        } else {
//            partsErrorLabel.setText(partType.getPartName() + " " + partQuality.getName() + " quality is not owned");
            return PartActionResult.PART_NOT_OWNED;
        }
    }

}
