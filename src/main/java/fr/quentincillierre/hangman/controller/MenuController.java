package fr.quentincillierre.hangman.controller;

import java.io.IOException;
import java.util.ArrayList;

import fr.quentincillierre.hangman.Category;
import fr.quentincillierre.hangman.Difficulty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    private ImageView backgroundImg;

    @FXML
    private MenuButton catogoriesList;

    @FXML
    private RadioButton easyRadio;

    @FXML
    private RadioButton mediumRadio;

    @FXML
    private RadioButton hardRadio;

    private Category selectedCategory = Category.FOOD;
    private Difficulty selectedDifficulty = Difficulty.EASY;

    @FXML
    public void initialize() {
        backgroundImg.setImage(new Image(getClass().getResource("/pictures/background.png").toExternalForm()));

        ToggleGroup difficultyGroup = new ToggleGroup();
        easyRadio.setToggleGroup(difficultyGroup);
        mediumRadio.setToggleGroup(difficultyGroup);
        hardRadio.setToggleGroup(difficultyGroup);
        easyRadio.setSelected(true);

        difficultyGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle == easyRadio) {
                selectedDifficulty = Difficulty.EASY;
            } else if (newToggle == mediumRadio) {
                selectedDifficulty = Difficulty.MEDIUM;
            } else if (newToggle == hardRadio) {
                selectedDifficulty = Difficulty.HARD;
            }
        });

        ArrayList<MenuItem> categories = new ArrayList<>();
        for (Category category : Category.values()) {
            MenuItem categoryItem = new MenuItem(category.toString());
            categoryItem.setOnAction(event -> {
                selectedCategory = category;
                catogoriesList.setText(category.toString());
            });
            categories.add(categoryItem);
        }

        catogoriesList.getItems().addAll(categories);
        catogoriesList.setText(selectedCategory.toString());
    }

    @FXML
    public void launchGame(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/quentincillierre/hangman/application/game-view.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root, 721, 466);

            GameController gameController = loader.getController();
            gameController.start(selectedCategory, selectedDifficulty);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            System.err.println("Play button failed: " + e.getMessage());
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR, "Unable to start the game. Please check the console for details.", ButtonType.OK);
            alert.setHeaderText("Game launch error");
            alert.showAndWait();
        }
    }

    @FXML
    public void exitApplication(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
