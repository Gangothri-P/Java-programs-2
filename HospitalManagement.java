
class Patient {
    int patientId;
    String name;
    int age;
    String disease;

    Patient(int patientId, String name, int age, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
    }

    void checkAgeCategory() {
        if (age < 18) {
            System.out.println("Category: Minor");
        } else if (age < 60) {
            System.out.println("Category: Adult");
        } else {
            System.out.println("Category: Senior Citizen");
        }
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Patient p1 = new Patient(101, "Rahul", 25, "Fever");
        Patient p2 = new Patient(102, "Ananya", 65, "Diabetes");

        System.out.println("Patient 1 Details");
        p1.displayDetails();
        p1.checkAgeCategory();

        System.out.println();

        System.out.println("Patient 2 Details");
        p2.displayDetails();
        p2.checkAgeCategory();
    }
}
