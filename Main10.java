import java.util.ArrayList;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Project {
    String projectName;
    int duration;
    String status;

    Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }
}

class Team {
    ArrayList<Employee> employees = new ArrayList<>();

    void addEmployee(Employee e) {
        for (Employee emp : employees) {
            if (emp.id == e.id) {
                System.out.println("Employee already allocated");
                return;
            }
        }

        employees.add(e);
        System.out.println(e.name + " allocated successfully");
    }

    void displayTeam() {
        System.out.println("\nTeam Members:");

        for (Employee e : employees) {
            System.out.println(e.id + " - " + e.name);
        }
    }
}

class ProjectManager extends Employee {

    ProjectManager(int id, String name) {
        super(id, name);
    }

    void displayProject(Project p) {
        System.out.println("Project Manager: " + name);
        System.out.println("Project Name: " + p.projectName);
        System.out.println("Duration: " + p.duration + " months");
        System.out.println("Status: " + p.status);
    }
}

public class Main10 {
    public static void main(String[] args) {

        Project p = new Project("Student Management", 6, "Ongoing");

        ProjectManager pm = new ProjectManager(101, "Rahul");

        Employee e1 = new Employee(102, "Sana");
        Employee e2 = new Employee(103, "Arun");

        Team t = new Team();

        pm.displayProject(p);

        t.addEmployee(e1);
        t.addEmployee(e2);

        // Duplicate allocation
        t.addEmployee(e1);

        t.displayTeam();
    }
}