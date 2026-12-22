import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * @Author Elizabeth Sutherland
 */

/**
 * Class that represents the tamagotchi cat. The int instance variables represent the various kinds of
 * health that the cat can have, a string represents its name, and ArrayLists store all the possible ints that
 * can be multiplied together, as well as a myriad of strings that represent possible calamities that can happen
 * to the cat.
 */
public class cat {
    private int foodHealth = 0;
    private int waterHealth = 0;
    private int loveHealth = 0;
    private String name;
    private String affected;
    private ArrayList<Integer> firstNum;
    private ArrayList<Integer> secondNum;
    private ArrayList<String > calamities = new ArrayList<>(List.of("got sick with the black plague", "developed a strong emotional attachment to caffeine",
            "sporadically decided to climb Mount Everest", "wished on a shooting star that ended up being a UFO",
            "listened to Harry Styles for 27 hours straight", "stopped to smell the roses for a little too long",
            "ghosted their situationship", "rizzed up the DJ"));

    /**
     * Creates an instance of the cat.
     * @param name represents the cat's name.
     */
    public cat (String name) {
        this.name = name;
        firstNum = new ArrayList<>();
        secondNum = new ArrayList<>();
    }

    /**
     * Displays the cat's stats after the user answers a question.
     */
    public void displayStats() {
        System.out.println(name + "'s stats:");
        System.out.print("Food Health: ");
        for (int i = 0; i < foodHealth; i++) {
            System.out.print("\uD83C\uDF55");
        }
        System.out.println();
        System.out.print("Water Health: ");
        for (int i = 0; i < waterHealth; i++) {
            System.out.print("\uD83D\uDCA7");

        }
        System.out.println();
        System.out.print("Love Health: ");
        for (int i = 0; i < loveHealth; i++) {
            System.out.print("\uD83D\uDC9C");

        }
        System.out.println();
        //System.out.println("Food Health: " + foodHealth + "/5");
        //System.out.println("Water Health: " + waterHealth + "/5");
        //System.out.println("Love Health: " + loveHealth + "/5");
    }

    /**
     * "Marks out" the 2-number combination that the user has been asked to multiply (if they answer it correctly).
     * @param first represents the first number that was multiplied
     * @param second represents the second number that was multiplied
     */

    public void markOut(int first, int second){
        firstNum.add(first);
        secondNum.add(second);
    }

    /**
     * Checks if the user has already multiplied the given pair integers.
     * @param first represents the first integer
     * @param second represents the second integer
     * @return true if already used, false if not
     */
    public boolean checkIfUsed(int first, int second) {
        if (firstNum.contains(first) && secondNum.contains(second)){
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Updates the cat's stats, incrementing the randomly chosen kind of health stat by 1 when the user
     * answers the question correctly.
     */
    public void updateStats() {
        Random rand = new Random();
        boolean updated = false;
        while (!updated) {
            int r = rand.nextInt(3) + 1;
            if (r == 1 && foodHealth != 5) {
                foodHealth++;
                updated = true;

            }
            if (r == 2 && waterHealth != 5) {
                waterHealth++;
                updated = true;

            }
            if (r == 3 && loveHealth != 5) {
                loveHealth++;
                updated = true;
            }
        }
    }

    // Same logic as update stats, but decreases a stat by 2 instead

    /**
     * Decreases a randomly chosen kind of stat by 2 when a calamity happens, using similar logic
     * as the UpdateStats method.
     */
    public void decreaseStats() {
        Random rand = new Random();
        boolean decreased = false;
        while (!decreased) {
            int r = rand.nextInt(3) + 1;
            if (r == 1 && foodHealth >= 2) {
                foodHealth -=2;
                decreased = true;
                affected = "foodHealth";

            }
            if (r == 2 && waterHealth >= 2) {
                waterHealth-=2;
                decreased = true;
                affected = "waterHealth";

            }
            if (r == 3 && loveHealth >= 2) {
                loveHealth-=2;
                decreased = true;
                affected = "loveHealth";
            }
        }
    }


    /**
     * Randomly selects a calamity to be imposed on the cat.
     * @return the selected calamity.
     */
    public String calamityChosen() {
        Random rand3 = new Random();
        int select = rand3.nextInt(calamities.size() - 1);
        String chosen = calamities.get(select);
        return chosen;
    }


    /**
     * Chooses whether to impose a calamity on the cat or not-- can't happen unless one of the stats
     * is greater than or equal to 2 and if two randomly chosen numbers from 1-10 match.
     */
    public void imposeCalamity() {
        Random rand2 = new Random();
        int num1 = rand2.nextInt(10);
        int num2 = rand2.nextInt(10);

        // If random numbers match and decreaseStats can be done
        if (num1 == num2) {
            if (!(foodHealth < 2 && waterHealth < 2 && loveHealth < 2)) {
                decreaseStats();
                System.out.println("Oh no! " + name + " " + calamityChosen() + ". As a result, their " + affected + " has decreased.");
            }
        }
    }


    /**
     * Checks if all the stats are equal to 5. If not, play resumes.
     * @return true if all stats are full, false if not.
     */
    public boolean allStatsFull() {
        if (foodHealth == 5 && waterHealth == 5 && loveHealth == 5) {
            return true;
        }
        else {
            return false;
        }
    }
}
