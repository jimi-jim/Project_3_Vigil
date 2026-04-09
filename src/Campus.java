import java.util.Hashtable;

/**
 * The campus class holds all the location objects in a hashtable and helps with sorting them.
 *
 * @author jvigil
 * @version 1
 */
public class Campus {
    private String campusName;
    private Hashtable<String, Location> locations;
    private Location startingLocation;
    private String fileName;

    /**
     * This is the default constructor for the Campus class.
     */
    public Campus() {
        locations = new Hashtable<>();
    }
    /**
     * This is the constructor for the Campus class that takes in a String to be used to name the campus.
     * @param name String variable used as the name of the campus object.
     */
    public Campus(String name) {
        this.campusName = name;
        locations = new Hashtable<>();
    }

    /**
     * This method takes in a location object and uses its name as a key to insert it into the hashtable of locations.
     * @param location Takes in the location that needs to be added into the hashtable.
     */
    public void addLocation(Location location) {
        if(!(location.getName() == null)) {
            String key = location.getName();
            locations.put(key, location);
            //System.out.println("\nLocation " + location.getName() + " added.\n");
        }
    }

    /**
     * This method takes in a key and returns the corresponding location in the hashtable.
     * @param name String variable used as the key in the hashtable.
     * @return this method returns the location linked to the key taken in.
     */
    public Location getLocation(String name) {
        return locations.get(name);
    }

    /**
     * This method takes in a String and changes the campus name to it.
     * @param name the String the campus name will be set to.
     */
    public void setCampusName(String name) {
        this.campusName=name;
    }

    /**
     * This method returns the name of the campus.
     * @return this returns the name of the campus
     */
    public String getCampusName() {
        return campusName;
    }

    /**
     * This method takes in a location object and sets the campus startingLocation variable to it.
     * @param start This is the location object taken in to set the campus starting location variable to.
     */
    public void setStartingLocation(Location start) {
        this.startingLocation = start;
    }

    /**
     * This method returns the startingLocation variable.
     * @return returns the startingLocation variable.
     */
    public Location getStartingLocation() {
        return startingLocation;
    }

    /**
     * This method sets the fileName variable to the String taken in.
     * @param name this variable is the String that fileName will be set to.
     */
    public void setFileName(String name) {
        this.fileName = name;
    }

    /**
     * This method returns the fileName variable in the form of a String.
     * @return This returns the fileName variable.
     */
    public String getFileName() {
        return fileName;
    }
}
