
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GymData gymData = new GymData();
        seedData(gymData);
        while (true) {
            System.out.println("\n===== Gym Management Menu =====");
            System.out.println("1. Add New Gym Class");
            System.out.println("2. Add Member to Gym Class");
            System.out.println("3. Print All Classes");
            System.out.println("4. Search Gym Class by Name");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice;
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }
            switch (choice) {
                case 1:
                    System.out.print("Enter class name: ");
                    String className = input.nextLine();
                    System.out.print("Enter trainer name: ");
                    String trainerName = input.nextLine();
                    System.out.print("Enter trainer specialty: ");
                    String trainerSpecialty = input.nextLine();
                    System.out.print("Enter trainer certification: ");
                    String certTitle = input.nextLine();
                    Certification cert = new Certification(certTitle);
                    Trainer trainer = new Trainer(trainerName, trainerSpecialty, cert);
                    GymClass newClass = new GymClass(className, trainer);
                    gymData.addClass(newClass);
                    System.out.println("Gym class added successfully!");
                    break;
                case 2:
                    System.out.print("Enter the class name to add member to: ");
                    String searchName = input.nextLine();
                    GymClass foundClass = gymData.searchClass(searchName);
                    if (foundClass != null) {
                        System.out.print("Enter member name: ");
                        String memberName = input.nextLine();
                        int age;
                        while (true) {
                            System.out.print("Enter member age: ");
                            try {
                                age = Integer.parseInt(input.nextLine());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Please enter a valid number for age.");
                            }
                        }
                        Member newMember = new Member(memberName, age);
                        foundClass.addMember(newMember);
                        System.out.println("Member added successfully!");
                    } else {
                        System.out.println("Class not found.");
                    }
                    break;
                case 3:
                    gymData.printAllClasses();
                    break;
                case 4:
                    System.out.print("Enter class name to search: ");
                    String search = input.nextLine();
                    GymClass result = gymData.searchClass(search);
                    if (result != null) {
                        System.out.println(result.toString());
                    } else {
                        System.out.println("Class not found.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    static void seedData(GymData gymData) {
        Trainer t1 = new Trainer("Sarah", "Yoga", new Certification("Certified Yoga Expert"));
        Trainer t2 = new Trainer("Ali", "Cardio", new Certification("Fitness Trainer Level 2"));
        Member m1 = new Member("Ahmad", 22);
        Member m2 = new Member("Lina", 19);
        Member m3 = new Member("Omar", 25);
        GymClass yoga = new GymClass("Yoga Basics", t1);
        GymClass cardio = new GymClass("Cardio Blast", t2);
        yoga.addMember(m1);
        yoga.addMember(m2);
        cardio.addMember(m3);
        gymData.addClass(yoga);
        gymData.addClass(cardio);
    }
}
