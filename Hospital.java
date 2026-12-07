class Patient {
    private int patientId;
    private String name;
    private int age;
    private String disease;
    private double consultationFee;

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        if (consultationFee > 0) {
            this.consultationFee = consultationFee;
        } else {
            System.out.println("Invalid Consultation Fee");
        }
    }

    public void displayPatientInfo() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

public class Hospital {
    public static void main(String[] args) {
        Patient p = new Patient();

        p.setPatientId(101);
        p.setName("Abhi");
        p.setAge(22);
        p.setDisease("Fever");
        p.setConsultationFee(500);

        p.displayPatientInfo();
    }
}
