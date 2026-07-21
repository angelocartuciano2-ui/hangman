package fr.quentincillierre.hangman.model;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class WordRepository {

    private String fileName;

    public WordRepository(String fileName){
        this.fileName = fileName;
    }

    public String getRandomWord() {
        List<String> words = new ArrayList<>();

        InputStream is = getClass().getResourceAsStream(this.fileName);

        try (Scanner scanner = new Scanner(new BufferedReader(new InputStreamReader(is)))) {
            while (scanner.hasNextLine()) {
                words.add(scanner.nextLine().trim().toUpperCase());
            }
        } 

        Random random = new Random();
        return words.get(random.nextInt(words.size()));
    }
}
