class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Doctor extends Person {
    boolean available = true;

    Doctor(String name) {
        super(name);
    }
}

class Patient extends Person {
    Patient(String name) {
        super(name);
    }
}

class Appointment {
    Doctor doctor;
    Patient patient;
    String date;
    double fee;

    Appointment(Doctor doctor, Patient patient, String date, double fee) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.fee = fee;
    }

    void display() {
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Patient: " + patient.name);
        System.out.println("Date: " + date);
        System.out.println("Fee: " + fee);
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Doctor d = new Doctor("Ravi");
        Patient p = new Patient("Abhi");

        if (d.available) {
            d.available = false;
            Appointment a = new Appointment(d, p, "07-12-2026", 500);
            a.display();
        } else {
            System.out.println("Appointment slot not available");
        }
    }
}