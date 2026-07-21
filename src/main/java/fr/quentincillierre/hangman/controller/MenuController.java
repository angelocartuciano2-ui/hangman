package fr.quentincillierre.hangman.controller;

import java.io.IOException;
import java.util.ArrayList;

import fr.quentincillierre.hangman.Category;
import fr.quentincillierre.hangman.model.HangmanModel;
import fr.quentincillierre.hangman.model.WordRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    private ImageView backgroundImg;

    @FXML
    private MenuButton catogoriesList;

     @FXML
    public void initialize() {
        backgroundImg.setImage(new Image(getClass().getResource("/pictures/background.png").toExternalForm()));

        ArrayList<MenuItem> categories = new ArrayList<>();

        for (Category category : Category.values()){
            MenuItem categoryItem = new MenuItem(category.toString());
            categories.add(categoryItem);

        }

        catogoriesList.getItems().addAll(categories);
        
    }

    public void launchGame(ActionEvent event) throws IOException{

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/quentincillierre/hangman/application/game-view.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 721, 466);

        GameController gameController = loader.getController();
        gameController.start(Category.FOOD);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        
        }

    

    
}
