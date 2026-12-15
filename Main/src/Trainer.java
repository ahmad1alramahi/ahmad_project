
public class Trainer extends Person {

    private String specialty;
    private Certification certification;

    public Trainer() {
        super();
        specialty = "";
        certification = new Certification();
    }

    public Trainer(String name, String specialty, Certification certification) {
        super(name);
        this.specialty = specialty;
        this.certification = certification;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setCertification(Certification certification) {
        this.certification = certification;
    }

    public Certification getCertification() {
        return certification;
    }

    public String toString() {
        return "\fTrainer - " + super.toString() + ", Specialty: " + specialty + ", " + certification.toString();
    }
}
