package UNO;

import java.util.ArrayList;
import java.util.Random;

public class Deck {

    Random rand = new Random();

    String[] colors = {"Red", "Yellow", "Green", "Blue"};
    ArrayList<String> allCards = new ArrayList<>();
    int direction = 1;
    int i = 0;
    int players = 0;
    int draws = 0;


    Deck() {

        for (String color : colors) {
            allCards.add("0 " + color);

            for (int i = 1; i <= 9; i++) {
                allCards.add(i + " " + color);
                allCards.add(i + " " + color);
            }

            allCards.add("Skip " + color);
            allCards.add("Skip " + color);
            allCards.add("Reverse " + color);
            allCards.add("Reverse " + color);
            allCards.add("Draw 2 " + color);
            allCards.add("Draw 2 " + color);
        }

        for (int i = 0; i < 4; i++) {
            allCards.add("Wild Card");
            allCards.add("Wild Draw Four");
        }
    }

    void iterator(){
        i = i + direction;
        i = i + players;
        i = Math.abs(i%players);
    }

    void helper(int ptr) {
        allCards.set(ptr, allCards.get(allCards.size() - 1));
        allCards.remove(allCards.size() - 1);
    }

    String assigencard() {

        int ptr = rand.nextInt(allCards.size());
        String temp = allCards.get(ptr);

        helper(ptr);

        return temp;

    }


    String takeone() {

        int ptr = rand.nextInt(allCards.size());

        while ((allCards.get(ptr).charAt(0) - '0') < 0 || (allCards.get(ptr).charAt(0) - '0') > 9) {

            ptr = rand.nextInt(allCards.size());

        }

        String temp = allCards.get(ptr);
        helper(ptr);
        return temp;

    }
}
