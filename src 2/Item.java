public class Item {
    private String name;
    private String message;

    public Item() {
        name=null;
        message=null;
    }

    public Item(String name, String message) {
        this.message = message;
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public String getMessage() {
        return this.message;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
