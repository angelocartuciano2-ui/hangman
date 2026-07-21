package fr.quentincillierre.hangman.controller;

import fr.quentincillierre.hangman.Category;
import fr.quentincillierre.hangman.model.HangmanModel;
import fr.quentincillierre.hangman.model.WordRepository;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

public class GameController {

    @FXML
    private Label wordLabel;

    @FXML
    private Label resultLabel;

    @FXML
    private ImageView hangmanImageView;

    @FXML
    private GridPane keyboardGrid;

    private HangmanModel model;

   
    @FXML
    public void initialize() {
        
    }

    public void start(Category category){
        WordRepository wordRepository;
        switch (category) {
            case MUSIC:
                wordRepository = new WordRepository("/music.txt");
                break;
            case FOOD :
                wordRepository = new WordRepository("/food.txt");
                break;
            case COUNTRY :
                wordRepository = new WordRepository("/country.txt");
                break;
            default:
                throw new IllegalArgumentException("No case for " + category.toString());
        }
        

        this.model = new HangmanModel(wordRepository.getRandomWord());

        //UI update with "_____"
        refreshUI();

        //Loading letters buttons
        generateKeyboard();

        resultLabel.setOpacity(0);
    }

    private void refreshUI() {
        wordLabel.setText(model.getHiddenWord());

        hangmanImageView.setImage(new Image(getClass().getResource( "/pictures/%s-hangman.png".formatted(model.getCurrentWrongs())).toExternalForm()));

        if (model.isLose() || model.isWin()){
            keyboardGrid.setDisable(true);
            wordLabel.setText(model.getWordToGuess());
            resultLabel.setOpacity(1);
            resultLabel.setAlignment(Pos.CENTER);
            if (model.isWin()){
                resultLabel.setText("Victory !");
                return;
            }

            else {
                resultLabel.setText("Game Over !");
                return;
            }
            
        }
    
    }

    private void generateKeyboard() {
        for (char c = 'A'; c <= 'Z'; c++){
            Button letterButton = new Button(String.valueOf(c));
        letterButton.setPrefSize(40, 40);

        letterButton.setStyle(
    "-fx-background-color: #4CAF50;" +
    "-fx-text-fill: violet;" +
    "-fx-font-weight: bold;" +
    "-fx-border-color: blue;" +
    "-fx-border-width: 2px;"
);

 

            letterButton.setOnAction(event -> {
                handleKeyboardInput(letterButton.getText());
            });

            int index = (int) c - 65;
            int col = index % 13;
            int row = index / 13;

            keyboardGrid.add(letterButton, col, row);
        }

    }

    public void handleKeyboardInput(String character){

        if (model.isWin() || model.isLose()){
            return;
        }
        if (character != null && character.length() == 1){

            char letter = Character.toUpperCase(character.charAt(0));

            if ('A' <= letter && letter <= 'Z'){
                model.tryLetter(letter);

                refreshUI();
            }
        }
    }
}