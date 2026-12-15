
public class Certification {

    private String title;

    public Certification() {
        title = "No Certification";
    }

    public Certification(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String toString() {
        return "Certification: " + title;
    }
}
