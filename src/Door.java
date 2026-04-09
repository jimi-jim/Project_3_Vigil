/**
 * The door class connects locations to each other through directional input and entering and starting locations.
 *
 * @author jvigil
 * @version 1
 */
public class Door{
    private String direction;
    private Location leavingLocation;
    private Location enteringLocation;

    /**
     * This is the default constructor for the Door class.
     */
    public Door() {
        this.direction=null;
        this.leavingLocation=null;
        this.enteringLocation=null;
    }

    /**
     * This is the constructor for the Door class that takes in a direction, leaving and starting location.
     * @param direction this is the direction variable that this door object will take on
     * @param leave this is the location object that this door object will set to the leavingLocation variable
     * @param enter this is the location object that this door object will set to the enteringLocation variable.
     */
    public Door(String direction, Location leave, Location enter) {
        this.direction=direction;
        this.leavingLocation=leave;
        this.enteringLocation=enter;
    }

    /**
     * This method returns the leavingLocation variable.
     * @return returns the leavingLocation variable.
     */
    public Location getLeaving() {
        return leavingLocation;
    }

    /**
     * This method returns the enteringLocation variable.
     * @return returns the enteringLocation variable.
     */
    public Location getEntering() {
        return enteringLocation;
    }

    /**
     * This method returns the direction variable.
     * @return returns the direction variable.
     */
    public String getDirection() {
        return direction;
    }

    /**
     * This method takes in a location object and sets the leavingLocation variable to it.
     * @param leave this location object is what the leavingLocation variable will be set to.
     */
    public void setLeaving(Location leave) {
        this.leavingLocation = leave;
    }

    /**
     * This method takes in a location object and sets the enteringLocation variable to it.
     * @param enter this location object is what the enteringLocation variable will be set to.
     */
    public void setEntering(Location enter) {
        this.enteringLocation = enter;
    }

    /**
     * This method takes in a String and sets the direction variable to it.
     * @param dir this location object is what the direction variable will be set to.
     */
    public void setDirection(String dir) {
        this.direction= dir;
    }

    /**
     * This method returns a String informing the user what direction to enter in order to get to the next location.
     * @return returns a String describing what direction the user can go to get to the next location.
     */
    public String describe() {
        return "You can go " + direction + " to get to " + enteringLocation.getName() + ".\n";
    }
}
