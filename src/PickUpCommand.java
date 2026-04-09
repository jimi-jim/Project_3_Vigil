/**
 * The PickUpCommand class implements UserInputCommand and updates the backpack with items as well as removing them from its location of origin.
 *
 * @author jvigil
 * @version 1
 */
public class PickUpCommand implements UserInputCommand {
    private String itemName;

    /**
     * This is the default constructor for the PickUpCommand class.
     * @param itemName this variable is used to declare the itemName variable.
     */
    public PickUpCommand(String itemName) {
        this.itemName = itemName;
    }

    /**
     * This method implements the UserInputCommand abstract class and adds an item to the backpack, removing it from the current location.
     * @return returns the item's message.
     */
    public String carryOut() {
        return TourStatus.getTourInstance().pickupItemFromLocation(itemName).getMessage();
    }
}
