/**
 * The DropCommand class implements UserInputCommand and is used to update items in the backpack and drop items into locations.
 *
 * @author jvigil
 * @version 1
 */
public class DropCommand implements UserInputCommand{
    private String itemName;

    /**
     * This is the default constructor for the DropCommand class.
     * @param itemName this variable is used to declare the itemName variable.
     */
    public DropCommand(String itemName) {
        this.itemName = itemName;
    }
    /**
     * This method implements the UserInputCommand abstract class and drops an item from the backpack, adding it to the current location.
     * @return returns a message confirming the item was dropped in the current location.
     */
    public String carryOut() {
        TourStatus.getTourInstance().dropItemFromBackpack(itemName);
        return itemName + " has been dropped in " + TourStatus.getTourInstance().getCurrentLocation().getName();
    }
}
