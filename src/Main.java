//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws FileNotFoundException{

        WordMatch w = new WordMatch("mississippi");
        System.out.println(w.scoreGuess("i"));
        System.out.println(w.scoreGuess("iss"));
        System.out.println(w.scoreGuess("issipp"));
        System.out.println(w.scoreGuess("mississippi"));
        WordMatch a = new WordMatch("aaaabb");
        System.out.println(a.scoreGuess("a"));
        System.out.println(a.scoreGuess("aa"));
        System.out.println(a.scoreGuess("aaa"));
        System.out.println(a.scoreGuess("aabb"));
        System.out.println(a.scoreGuess("c"));
        WordMatch game = new WordMatch("concatenation");
        System.out.println(game.scoreGuess("ten"));
        System.out.println(game.scoreGuess("nation"));
        System.out.println(game.findBetterGuess("ten", "nation"));
        System.out.println(game.scoreGuess("con"));
        System.out.println(game.scoreGuess("cat"));
        System.out.println(game.findBetterGuess("con", "cat"));
        System.out.println("-------------------");
        System.out.println(iterateThroughFile());
    }

    public static int iterateThroughFile() throws FileNotFoundException {
        int score = 0;
        String betterguess = "";
        File f = new File("Guesses.txt");
        Scanner s = new Scanner(f);
        while (s.hasNextLine()) {
            WordMatch w = new WordMatch(s.next());
            betterguess = w.findBetterGuess(s.next(), s.next());
            score += w.scoreGuess(betterguess);
        }
        return score;
    }
}