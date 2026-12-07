class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Doctor extends Person {
    String specialization;

    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }
}

class Patient extends Person {
    int patientId;

    Patient(String name, int age, int patientId) {
        super(name, age);
        this.patientId = patientId;
    }
}

class Appointment {
    Doctor doctor;
    Patient patient;
    String date;
    double fee;

    static String bookedSlot = "";

    Appointment(Doctor doctor, Patient patient, String date, double fee) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.fee = fee;
    }

    void bookAppointment() {
        if (!bookedSlot.equals(date)) {
            bookedSlot = date;
            System.out.println("Appointment Booked Successfully");
            displayDetails();
        } else {
            System.out.println("Appointment Slot Not Available");
        }
    }

    void displayDetails() {
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Patient: " + patient.name);
        System.out.println("Date: " + date);
        System.out.println("Consultation Fee: " + fee);
    }
}

public class Main6 {
    public static void main(String[] args) {

        Doctor d = new Doctor("Dr. Arun", 40, "Cardiology");
        Patient p1 = new Patient("Rahul", 22, 101);
        Patient p2 = new Patient("Sana", 20, 102);

        Appointment a1 = new Appointment(d, p1, "10-12-2026", 500);
        Appointment a2 = new Appointment(d, p2, "10-12-2026", 500);

        a1.bookAppointment();

        System.out.println();

        a2.bookAppointment();
    }
}