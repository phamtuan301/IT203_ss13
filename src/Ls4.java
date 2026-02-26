import java.util.LinkedList;

class Patient {
    String name;
    boolean isEmergency;
    public Patient(String name, boolean isEmergency) {
        this.name = name;
        this.isEmergency = isEmergency;
    }
}

public class Ls4 {
    private LinkedList<Patient> queue;
    public Ls4() {
        queue = new LinkedList<>();
    }

    public void patientCheckin(String name) {
        queue.addLast(new Patient(name, false));
        System.out.println("Benh nhan thuong: " + name);
    }

    public void emergencyCheckin(String name) {
        queue.addFirst(new Patient(name, true));
        System.out.println("Benh nhan cap cuu: " + name);
    }

    public void call() {
        if (queue.isEmpty()) {
            System.out.println("Khong co benh nhan");
            return;
        }
        Patient p = queue.removeFirst();
        if (p.isEmergency) {
            System.out.println("Dang cap cuu: " + p.name);
        } else {
            System.out.println("Dang kham: " + p.name);
        }
    }

    public static void main(String[] args) {
        Ls4 emergencyRoom = new Ls4();
        emergencyRoom.patientCheckin("A");
        emergencyRoom.patientCheckin("B");
        emergencyRoom.emergencyCheckin("C");
        emergencyRoom.call();
        emergencyRoom.call();
        emergencyRoom.call();
    }
}