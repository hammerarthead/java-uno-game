
package UNO;
import java.util.ArrayList;
import java.util.Scanner;

public class PlayGame {

    public static String placecard(Scanner scanner, String currentcard, String prevcard, Deck deck) {

        if (currentcard.contains("Wild Draw Four")) {

            System.out.println("Enter a color");
            String colorinput = scanner.nextLine();

            while (!colorinput.equals("Red") && !colorinput.equals("Green") && !colorinput.equals("Yellow") && !colorinput.equals("Blue")) {
                colorinput = scanner.nextLine();
            }

            prevcard = colorinput;

            deck.draws = 4;

        } else if (currentcard.contains("Wild Card")) {

            System.out.println("Enter a color");
            String colorinput = scanner.nextLine();

            while (!colorinput.equals("Red") && !colorinput.equals("Green") && !colorinput.equals("Yellow") && !colorinput.equals("Blue")) {

                colorinput = scanner.nextLine();

            }
            prevcard = colorinput;
        } else if (currentcard.contains("Skip")) {

            deck.iterator();
            prevcard = currentcard;

        } else if (currentcard.contains("Reverse")) {
            deck.direction = -1 * deck.direction;
            prevcard = currentcard;

        } else if (currentcard.contains("Draw 2")) {

            deck.draws = 2;
            prevcard = currentcard;


        } else {

            prevcard = currentcard;

        }

        return prevcard;
    }

    public static boolean validcard(String getcolor, String getnum, String prevcolor, String prevnum, String currentcard) {

        if (currentcard.contains("Wild") ||
                getcolor.equals(prevcolor) ||
                getnum.equals(prevnum)) {

            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to UNO THE GAME");


        System.out.println("Enter number of Players that will Play");

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();
        scanner.nextLine();

        if (x == 1 || x > 6) return;

        Deck deck = new Deck();  // created just to use assign function

        ArrayList<Players> users = new ArrayList<>();

        int count = 1;

        while (count <= x) {  // creating players

            System.out.print("Enter a name for Player" + count + ": ");

            String name = scanner.nextLine();
            Players temp = new Players(name);

            for (int i = 1; i <= 7; i++) { // assigning cards to player
                temp.cards.add(deck.assigencard());
            }

            users.add(temp);
            count++;
        }

        System.out.println();

//        default
//        direction would be 0 to n -1;
//        when reverse it gets n - 1 to 0;

        int totalwinner = 0;

        String prevcard = deck.takeone();
        deck.players = users.size();

//       main game part

        while (totalwinner < x - 1) {

            int i = deck.i;

            Players getuser = users.get(i);

            while (deck.draws > 0) {
                getuser.cards.add(deck.assigencard());
                deck.draws--;
            }

            System.out.println(getuser.name + "'s" + " turn");
            System.out.println("Available Cards: " + getuser.cards);
            System.out.println("Last card played: " + prevcard);
            System.out.println("Pick a card");

            int input = scanner.nextInt() - 1;

            if (input < 0 || input >= getuser.cards.size()) continue;

            //gives us current color, num and prev color,num
            String currentcard = getuser.cards.get(input);
            String[] current = currentcard.split(" ");
            String getcolor = current[current.length - 1];
            String getnum = current[0];

            String[] prev = prevcard.split(" ");
            String prevcolor = prev[prev.length - 1];
            String prevnum = prev[0];

            if (validcard(getcolor, getnum, prevcolor, prevnum, currentcard)) {

                prevcard = placecard(scanner, currentcard, prevcard, deck);

            } else {

                // the user might have pressed number. give user another chance to pick.

                System.out.println("Press Y if you want to pick a Card from the Deck");
                System.out.println("Press N if you want to pick another card");
                System.out.print("Enter your input: ");

                char ch = scanner.next().charAt(0);

                if (ch == 'N') {
                    continue;
                } else {

                    currentcard = deck.assigencard();
                    current = currentcard.split(" ");
                    getcolor = current[current.length - 1];
                    getnum = current[0];
                    System.out.println("You have got" + currentcard);
                    if (validcard(getcolor, getnum, prevcolor, prevnum, currentcard)) {

                        System.out.println("Do you Want to use this Card (Y/N)");

                        ch = scanner.next().charAt(0);

                        if (ch == 'Y') { //  call placecard function

                            prevcard = placecard(scanner, currentcard, prevcard, deck);
                            getuser.cards.add(currentcard);
                            input = getuser.cards.size() - 1;

                        } else {
                            getuser.cards.add(currentcard);
                            deck.iterator();
                            continue;
                        }

                    } else {

                        System.out.println("Bad Luck!");
                        getuser.cards.add(currentcard);
                        deck.iterator();
                        continue;
                    }
                }
            }

            getuser.cards.set(input, getuser.cards.getLast());
            getuser.cards.removeLast();

            if (getuser.cards.isEmpty()) {
                System.out.println(getuser.name + " wins!");
                users.remove(i);
                deck.players = users.size();
                totalwinner++;
            }

            deck.iterator();
        }

        System.out.println("Loser: " + users.getLast().name);
        System.out.println("Thanks For Playing");

        scanner.close();
    }
}
