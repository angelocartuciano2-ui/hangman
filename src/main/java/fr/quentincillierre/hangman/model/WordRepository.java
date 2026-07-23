package fr.quentincillierre.hangman.model;

import fr.quentincillierre.hangman.Difficulty;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class WordRepository {

    private final String fileName;

    public WordRepository(String fileName) {
        this.fileName = fileName;
    }

    public String getRandomWord() {
        return getRandomWord(Difficulty.EASY);
    }

    public String getRandomWord(Difficulty difficulty) {
        List<String> words = loadWords(this.fileName);
        if (words.isEmpty() && !"/words.txt".equals(this.fileName)) {
            words = loadWords("/words.txt");
        }

        List<String> filtered = filterWords(words, difficulty);
        if (filtered.isEmpty() && !words.isEmpty()) {
            filtered.addAll(words);
        }

        if (filtered.isEmpty()) {
            throw new IllegalStateException("No words available for category " + this.fileName + " at difficulty " + difficulty);
        }

        Random random = new Random();
        return filtered.get(random.nextInt(filtered.size()));
    }

    private List<String> loadWords(String resourceName) {
        List<String> words = new ArrayList<>();
        InputStream is = getClass().getResourceAsStream(resourceName);
        if (is != null) {
            try (Scanner scanner = new Scanner(new BufferedReader(new InputStreamReader(is)))) {
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine().trim();
                    if (!line.isEmpty()) {
                        words.add(line.toUpperCase());
                    }
                }
            }
        }
        return words;
    }

    private List<String> filterWords(List<String> words, Difficulty difficulty) {
        List<String> filtered = new ArrayList<>();
        for (String word : words) {
            int letters = word.replaceAll("[^A-Z]", "").length();
            if (difficulty == Difficulty.EASY && letters <= 5) {
                filtered.add(word);
            } else if (difficulty == Difficulty.MEDIUM && letters >= 6 && letters <= 8) {
                filtered.add(word);
            } else if (difficulty == Difficulty.HARD && letters >= 9) {
                filtered.add(word);
            }
        }
        return filtered;
    }
}
