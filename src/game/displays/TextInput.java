package game.displays;

import edu.monash.fit2099.engine.displays.Display;

import java.util.Scanner;

/**
 * Class that manages arbitrary text input.
 *
 * @author Anthony Wilson
 */
public class TextInput {

    /**
     * Input scanner
     */
    private final Scanner keyboard;

    /**
     * A Display for printing to the console
     */
    private final Display display;

    /**
     * {@link TextInput} constructor that
     * creates a Scanner and stores a Display.
     * 
     * @param display A {@link Display} object for displaying text.
     */
    public TextInput(Display display) {
        this.keyboard = new Scanner(System.in);
        this.display = display;
    }

    /**
     * Print a prompt for the user, and read a line
     * of text from the keyboard.
     * 
     * @param prompt The prompt that is displayed to the user
     * @return the first line of text typed by the keyboard
     */
    public String readString(String prompt) {
        display.print(prompt);
        return this.keyboard.nextLine();
    }
}
