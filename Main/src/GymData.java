
import java.util.ArrayList;

public class GymData {

    private ArrayList<GymClass> classes;

    public GymData() {
        classes = new ArrayList<>();
    }

    public void addClass(GymClass gymClass) {
        classes.add(gymClass);
    }

    public void printAllClasses() {
        for (GymClass c : classes) {
            System.out.println(c.toString());
        }
    }

    public GymClass searchClass(String name) {
        for (GymClass c : classes) {
            if (c.getClassName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }
}
