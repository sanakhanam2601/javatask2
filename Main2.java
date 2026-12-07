class Employee {
    int id;
    String name;
    String department;

    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

class TeachingStaff extends Employee {
    String subject;
    int hours;

    TeachingStaff(int id, String name, String department,
                  String subject, int hours) {
        super(id, name, department);
        this.subject = subject;
        this.hours = hours;
    }

    void calculateSalary() {
        System.out.println("Teaching Salary: " + (hours * 500));
    }

    void showDetails() {
        display();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + hours);
        calculateSalary();
    }
}

class NonTeachingStaff extends Employee {
    String jobRole;
    int hours;

    NonTeachingStaff(int id, String name, String department,
                     String jobRole, int hours) {
        super(id, name, department);
        this.jobRole = jobRole;
        this.hours = hours;
    }

    void calculateSalary() {
        System.out.println("Non-Teaching Salary: " + (hours * 200));
    }

    void showDetails() {
        display();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + hours);
        calculateSalary();
    }
}

public class Main2 {
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff(
            101, "Arun", "CSE", "Java", 20
        );

        NonTeachingStaff n = new NonTeachingStaff(
            102, "Rahul", "Admin", "Clerk", 20
        );

        t.showDetails();

        System.out.println();

        n.showDetails();
    }
}