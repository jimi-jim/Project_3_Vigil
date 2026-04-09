/**
 * The InvalidCommand class implements UserInputCommand and handles all user prompts that do not fall under the other command inputs, giving and error and list of available commands.
 *
 * @author jvigil
 * @version 1
 */
public class InvalidCommand implements UserInputCommand{
    private String invalidCommand;

    /**
     * This is the default constructor for the InvalidCommand class.
     * @param invalidCommand this variable is used to declare the invalidCommand variable.
     */
    public InvalidCommand(String invalidCommand) {
        this.invalidCommand = invalidCommand;
    }

    /**
     * This method implements the UserInputCommand abstract class and lists acceptable commands to be used.
     * @return returns a string containing valid commands.
     */
    public String carryOut() {
        String x="";
        if(!invalidCommand.equals("q")) {
            x += "Error. Invalid command.\n";
            x += "List of commands:\nMovement: \t(n)\t(e)\t(s)\t(w)\nOpen Backpack:\t(b)\nPickup Item:\t(p) or (p) [item name]\nDrop item:\t(d) or (drop) [item name]\nQuit:\t(q)";
        }
        else
            x+= "Exiting program now.";
        return x;
    }
}
