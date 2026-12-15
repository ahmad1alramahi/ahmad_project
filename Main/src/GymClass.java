
import java.util.ArrayList;

public class GymClass {

    private String className;
    private Trainer trainer;
    private ArrayList<Member> members;

    public GymClass() {
        className = "";
        trainer = new Trainer();
        members = new ArrayList<>();
    }

    public GymClass(String className, Trainer trainer) {
        this.className = className;
        this.trainer = trainer;
        members = new ArrayList<>();
    }

    public void addMember(Member m) {
        members.add(m);
    }

    public String getClassName() {
        return className;
    }

    public String toString() {
        StringBuilder info = new StringBuilder();
        info.append("\fClass: ").append(className);
        info.append("\n").append(trainer.toString());
        info.append("\nMembers:\n");
        for (Member m : members) {
            info.append(m.toString()).append("\n");
        }
        return info.toString();
    }
}
