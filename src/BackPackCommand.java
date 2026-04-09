public class BackPackCommand implements UserInputCommand{
    public BackPackCommand() {
    }
    public String carryOut() {
        return TourStatus.getTourInstance().listBackpackItems();
    }
}
