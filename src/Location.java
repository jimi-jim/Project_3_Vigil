import java.util.ArrayList;

/**
 * The location class holds information about a location's name, description, and holds an arraylist of doors for each location.
 *
 * @author jvigil
 * @version 1
 */
public class Location {
    private String name;
    private String description;
    private boolean haveVisited;
    private ArrayList<Door> doors;
    private ArrayList<Item> items;

    /**
     * This is the default constructor for the Location class.
     */
    public Location() {
        doors = new ArrayList<>();
        items = new ArrayList<>();
    }

    /**
     * This is the constructor for the Location class that takes in a name and description.
     * @param name the name of the location.
     * @param description a brief description of the location.
     */
    public Location(String name, String description) {
        this.name=name;
        this.description=description;
        doors = new ArrayList<>();
        items = new ArrayList<>();
    }

    /**
     * This method returns the name variable.
     * @return returns the name variable.
     */
    public String getName() {
        return name;
    }

    /**
     * This method returns the description variable.
     * @return returns the description variable.
     */
    public String getDescription() {
        return description;
    }

    /**
     * This method returns the boolean variable haveVisited.
     * @return returns the haveVisited variable.
     */
    public boolean getHaveVisited() {
        return haveVisited;
    }

    /**
     * This method takes in a String and sets the name variable to it.
     * @param name this is a String variable the name variable will be set to.
     */
    public void setName(String name) {
        this.name=name;
    }

    /**
     * This method takes in a String and sets the description variable to it.
     * @param description the String variable the description variable will be set to.
     */
    public void setDescription(String description) {
        this.description=description;
    }

    /**
     * This method takes in a boolean variable and sets the haveVisited variable to it.
     * @param v this boolean is the variable the haveVisited variable is set to.
     */
    public void setHaveVisited(boolean v) {
        this.haveVisited = v;
    }

    /**
     * This method goes through the arraylist of doors and calls the describe method to give a description of each one.
     * @return returns a description of each door in the arraylist for this location object.
     */
    public String describeDoors() {
        String description = "";
        for (Door door : doors) {
            description += door.describe();
        }
        return description;
    }

    /**
     * This method checks the arraylist of doors for a door that matches the entering location and direction and moves on to the next location.
     * @param direction this is the direction taken in to move to the next location .
     * @return returns the location object that will be moved on to in the tour.
     */
    public Location leaveLocation(String direction) {
        //Location loc = new Location();
        for(int i=0; i < doors.size(); i++) {
            if(doors.get(i).getDirection().equals(direction) && doors.get(i).getLeaving().getName().equals(this.name))
                return doors.get(i).getEntering();
        }
            //changes havevisted to true and returns the next location based off direction
        return null;
    }

    /**
     * This method takes in a Door object and adds it to this location's door arraylist.
     * @param door this is the Door object that will be added into the doors arraylist.
     */
    public void addDoor(Door door) {
        doors.add(door);
    }

    /**
     * This method takes in an item name and returns the Item object.
     * @param name this is a String variable that is used to track down the Item object the name is attached to.
     * @return returns the item object connected to the item name taken in.
     */
    public Item getItemNamed(String name) {
        for(int i=0; i< items.size(); i++) {
            if(items.get(i).getName().equalsIgnoreCase(name)) {
                return items.get(i);
            }
        }
        return null;
    }

    /**
     * This method takes in an item and adds it to the location.
     * @param item this is the Item object that will be added to the location.
     */
    public void addItem(Item item) {
        items.add(item);
    }

    /**
     * This method takes in an item and removes it from the location.
     * @param item this is the Item object that will be removed to the location.
     */
    public void removeItem(Item item) {
        items.remove(item);
    }

    /**
     * This method lists all the items in a location.
     * @return this method returns a string of all the items listed in the location.
     */
    public String getItemsInLocation() {
        String x = "";
        for (Item item : items) {
            x+=("\n" +item.getName());
        }
        return x;
    }

    /**
     * This method lists the location description and list of its items.
     * @return this method returns a string containing the location description and list of items.
     */
    public String describeLocation() {
        return this.description + "\n" + getItemsInLocation();
    }

}
