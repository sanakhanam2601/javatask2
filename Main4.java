abstract class Attendance {

    abstract void calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Attendance Report");
    }
}

class OfficeAttendance extends Attendance {
    int loginTime = 9;
    int logoutTime = 17;

    void calculateWorkingHours() {
        System.out.println("Office Working Hours: " +
                           (logoutTime - loginTime));
    }
}

class RemoteAttendance extends Attendance {
    int workingHours = 6;

    void calculateWorkingHours() {
        System.out.println("Remote Working Hours: " + workingHours);
    }
}

public class Main4 {
    public static void main(String[] args) {

        OfficeAttendance o = new OfficeAttendance();
        RemoteAttendance r = new RemoteAttendance();

        o.displayAttendance();
        o.calculateWorkingHours();

        System.out.println();

        r.displayAttendance();
        r.calculateWorkingHours();
    }
}