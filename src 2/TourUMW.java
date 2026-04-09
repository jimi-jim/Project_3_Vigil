import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * TourUMW is the main class where the campus is set up and navigated.
 *
 * @author jvigil
 * @version 1
 */
public class TourUMW {
    /**
     * This method reads in a file and creates each respective location and attached door, and returns the set-up campus object.
     *
     * @param    s    takes in a scanner object to read in the file name
     * @return    returns the campus object that gets set up
     */
    public static Campus setUpCampus(Scanner s) {
        System.out.print("Please enter the file name of the campus: \t");
        String fileName = s.nextLine();
        File myObj = new File("data/"+fileName);

        ArrayList<String> data = new ArrayList<>();

        // try-with-resources: Scanner will be closed automatically
        try (Scanner inStream = new Scanner(myObj)) {
            while (inStream.hasNextLine()) {
                String d = inStream.nextLine();
                data.add(d);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
        }

        Campus camp = new Campus(data.getFirst());
        camp.setFileName(fileName);

        //find end index for reading locations
        int endInd = data.size();
        for(int i=3; i<endInd; i++) {
            if(data.get(i).equals("*****")) {
                endInd = i;
                //System.out.println("End of location list index: \t" + endInd);
            }
        }

        //System.out.println("first ending index: " + endInd +"\n" + data.get(endInd));


        String description = "";
        int count = 0;


        //establish all locations - fix looping issues
        for(int i=3; i<endInd;i++){
            Location tempL = new Location();
            for(int l = i; l < endInd; l++) {
                if(data.get(l-1).equals("+++")||data.get(l-1).equals("Locations:")) {
                    tempL.setName(data.get(l));
                }
                else if(!data.get(l).equals("+++")&&!data.get(l).equals("*****")) {
                    description += data.get(l) + " ";
                }
                else {
                    tempL.setDescription(description);
                    description = "";
                    camp.addLocation(tempL);
                    i = l;
                    l = endInd;
                    if(count == 0) {
                        camp.setStartingLocation(tempL);
                        count++;
                    }
                }
            }
        }

        int temp=endInd;
        endInd= data.size();

        for(int i=temp+1; i<endInd; i++) {
            if(data.get(i).equals("*****")) {
                endInd = i;
                //System.out.println("End of location list index: \t" + endInd);
            }
        }

        //Door Setup
        for(int i = temp+2; i < endInd; i++) {
            Door tempD = new Door();
            if(!(data.get(i).equals("*****"))) {
                for (int l = 0; l < 3; l++) {
                    if (l == 0) {
                        tempD.setLeaving(camp.getLocation(data.get(i)));
                    } else if (l == 1) {
                        tempD.setDirection(data.get(i));
                    } else if (l == 2) {
                        tempD.setEntering(camp.getLocation(data.get(i)));
                    }
                    i++;
                }
                camp.getLocation(tempD.getLeaving().getName()).addDoor(tempD);
            }
        }

        //Item Setup
        for(int i=endInd+2; i<data.size(); i++) {
            Item tempI = new Item();
            if(!(data.get(i).equals("*****"))) {
                for (int l = 0; l < 3; l++) {
                    if (l == 0) {
                        tempI.setName(data.get(i));
                        //System.out.println("Item Name: " + data.get(i));
                    } else if (l == 1) {
                        camp.getLocation(data.get(i)).addItem(tempI);
                        //System.out.println("Item added to: " + camp.getLocation(data.get(i)).getName());
                    } else if (l == 2) {
                        tempI.setMessage(data.get(i));
                        //System.out.println("Item message: " + data.get(i));
                    }
                    i++;
                }
            }
        }

        return camp;
    }

    /**
     * This method takes in the user input and calls a class implementing UserInputCommand depending on the input.
     *
     * @param    p    takes in user input
     * @return    returns the initialized object so it can utilize its carryOut method.
     */
    public static UserInputCommand parseInput(String p) {
        UserInputCommand x;
        if(p.equals("n")||p.equals("s")||p.equals("e")||p.equals("w")) {
            x = new MovementCommand(p);
        }
        else if(p.equals("b")||p.equals("backpack")) {
            x = new BackPackCommand();
        }
        else if(p.startsWith("p ") || p.startsWith("pickup ")){
            String i="";
            if(p.startsWith("p ")) {
                i = p.substring(2);
            }
            else {
                i = p.substring(7);
            }
                x = new PickUpCommand(i);
        }
        else if(p.startsWith("d ")||p.startsWith("drop ")) {
            String i="";
            if(p.startsWith("d ")) {
                i = p.substring(2);
            }
            else {
                i = p.substring(5);
            }
            x = new DropCommand(i);
        }
        else
            x = new InvalidCommand(p);
        return x;
    }

    /**
     * This is the main method that runs all the code.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String prompt="";

        Campus test = setUpCampus(input);
        TourStatus tour = TourStatus.getTourInstance();

        tour.setCampus(test);
        tour.setCurrentLocation(test.getStartingLocation());

        System.out.println(tour.getCurrentLocation().getName());
        System.out.println(tour.getCurrentLocation().getDescription());
        System.out.println("- - - - -\n" + tour.getCurrentLocation().describeDoors() + "- - - - -");

        while(!prompt.equals("q")) {
            prompt = input.nextLine();
            System.out.println(parseInput(prompt).carryOut());
        }
    }
}