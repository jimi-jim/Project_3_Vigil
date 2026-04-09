/**
 * The MovementCommand class implements UserInputCommand and is used to update and display all movement inputs.
 *
 * @author jvigil
 * @version 1
 */
public class MovementCommand implements UserInputCommand{
    private String direction;

    /**
     * This is the default constructor for the MovementCommand class.
     * @param direction this variable is used to declare the direction variable.
     */
    public MovementCommand(String direction) {
        this.direction = direction;
    }

    /**
     * This method implements the UserInputCommand abstract class and updates location information, moving the user to desired location.
     * @return returns location name, description, list of doors, and items.
     */
    public String carryOut() {
        TourStatus.getTourInstance().updateTourLocation(direction);
        String x = "";
        x += (TourStatus.getTourInstance().getCurrentLocation().getName() + "\n");
        if(!TourStatus.getTourInstance().getCurrentLocation().getHaveVisited()) {
            x += (TourStatus.getTourInstance().getCurrentLocation().getDescription());
        }
        x += ("\n- - - - -\n" + TourStatus.getTourInstance().getCurrentLocation().describeDoors() + "- - - - -");
        if(!TourStatus.getTourInstance().getCurrentLocation().getItemsInLocation().isEmpty()) {
            x += ("\nItems in " + TourStatus.getTourInstance().getCurrentLocation().getName() + ": " + TourStatus.getTourInstance().getCurrentLocation().getItemsInLocation());
        }
        return x;
    }
}
