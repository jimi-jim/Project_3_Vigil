import java.util.ArrayList;

/**
 * The tour status class joins all the other classes together to help the tour function correctly.
 *
 * @author jvigil
 * @version 1
 */
public class TourStatus {
    private Campus campus;
    private Location currentLocation;
    private ArrayList<Item> backpack;
    private static TourStatus tourInstance = null;


    /**
     * This is the default constructor for the TourStatus class.
     */
    private TourStatus(){
        backpack = new ArrayList<>();

    }

    /**
     * This method takes in a campus object and sets the campus variable to it.
     * @param campus this is the campus object the campus variable will be set to.
     */
    public void setCampus(Campus campus) {
        this.campus = campus;
    }

    /**
     * This method initializes the tourInstance object to be used universally.
     * @return this method returns the TourStatus object of tour instance so that all TourStatus objects point to the same memory.
     */
    public static TourStatus getTourInstance() {
        if(tourInstance==null) {
            tourInstance = new TourStatus();
        }
        return tourInstance;
    }

    /**
     * This method take in a location object and sets the currentLocation variable to it.
     * @param loc this is the location object the currentLocation variable will be set to.
     */
    public void setCurrentLocation(Location loc) {
        this.currentLocation = loc;
    }

    /**
     * This method returns the campus variable.
     * @return returns the campus variable.
     */
    public Campus getCampus() {
        return this.campus;
    }

    /**
     * This method returns the currentLocation variable.
     * @return returns the currentLocation variable.
     */
    public Location getCurrentLocation() {
        return this.currentLocation;
    }

    /**
     * This method takes in a direction and updates the currentLocation to the corresponding direction entered so long as it is a valid direction.
     * @param direction this variable takes in a direction and updates the currentLocation
     */
    public void updateTourLocation(String direction) {
        currentLocation.setHaveVisited(true);
        if(!(currentLocation.leaveLocation(direction)==null)) {
            currentLocation = currentLocation.leaveLocation(direction);
        }
        else if(direction.equals("q")) {
            System.out.println("Exiting now.");
        }
        else
            System.out.println("Error. Please enter a valid direction.\n");
    }

    /**
     * This method takes in an item name and removes it from the backpack, adding it to the current location.
     * @param name this is the name of the item that will be dropped.
     */
    public void dropItemFromBackpack(String name) {
        for(int i=0; i<backpack.size(); i++) {
            if(backpack.get(i).getName().equalsIgnoreCase(name)) {
                currentLocation.addItem(backpack.get(i));
                backpack.remove(i);
            }
        }
    }

    /**
     * This method takes in the name of an item, adds it to the backpack, and removes it from the current location.
     * @param name this is the name of the item that will be picked up.
     * @return this method returns the item object that was picked up.
     */
    public Item pickupItemFromLocation(String name) {
        backpack.add(currentLocation.getItemNamed(name));
        currentLocation.removeItem(currentLocation.getItemNamed(name));
        return backpack.getLast();
    }

    /**
     * This method lists all items in the backpack.
     * @return this method returns a list of items in the backpack.
     */
    public String listBackpackItems() {
        String x="Backpack Contents:\n+++++\n";
        for (Item item : backpack) {
            x += (item.getName() + "\n");
        }
        return x + "+++++";
    }

}
