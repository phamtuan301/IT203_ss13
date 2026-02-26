import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Patient1 {

    private String id;
    private String fullName;
    private int age;
    private String diagnosis;

    public Patient1(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return "| ID : " + id +
                " | FullName : " + fullName +
                " | Age : " + age +
                " | Diagnosis : " + diagnosis + " |";
    }
}

public class PatientManager {

    private static ArrayList<Patient1> patientList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static Patient1 findById(String id) {

        for (Patient1 p : patientList) {

            if (p.getId().equals(id)) {
                return p;
            }

        }

        return null;
    }

    public static void addPatient() {

        System.out.print("Nhập ID bệnh nhân: ");
        String id = scanner.nextLine();

        if (findById(id) != null) {

            System.out.println("ID đã tồn tại.");
            return;

        }

        System.out.print("Nhập tên bệnh nhân: ");
        String name = scanner.nextLine();

        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = scanner.nextLine();

        Patient1 patient = new Patient1(id, name, age, diagnosis);

        patientList.add(patient);

        System.out.println("Bệnh nhân đã được thêm thành công.");
    }

    public static void updateDiagnosis() {

        System.out.print("Nhập ID bệnh nhân để cập nhật chẩn đoán: ");
        String id = scanner.nextLine();

        Patient1 patient = findById(id);

        if (patient == null) {

            System.out.println("Không tìm thấy bệnh nhân.");
            return;

        }

        System.out.print("Nhập chẩn đoán mới: ");
        String newDiagnosis = scanner.nextLine();

        patient.setDiagnosis(newDiagnosis);

        System.out.println("Chẩn đoán đã được cập nhật.");
    }

    public static void removePatient() {

        System.out.print("Nhập ID bệnh nhân để xuất viện: ");
        String id = scanner.nextLine();

        Patient1 patient = findById(id);

        if (patient == null) {

            System.out.println("Không tìm thấy bệnh nhân với ID đã cho.");
            return;

        }

        patientList.remove(patient);

        System.out.println("Bệnh nhân đã xuất viện.");
    }

    public static void sortPatients() {

        Collections.sort(patientList, new Comparator<Patient1>() {

            @Override
            public int compare(Patient1 p1, Patient1 p2) {

                if (p2.getAge() != p1.getAge()) {

                    return p2.getAge() - p1.getAge();

                }

                return p1.getFullName().compareTo(p2.getFullName());
            }

        });

        System.out.println("Danh sách bệnh nhân đã được sắp xếp.");
    }

    public static void displayPatients() {

        if (patientList.isEmpty()) {

            System.out.println("Danh sách trống.");
            return;

        }

        System.out.println("==========Danh sách bệnh nhân==========");

        for (Patient1 patient : patientList) {

            System.out.println(patient);

        }

    }

    public static void showMenu() {

        System.out.println("\n================ MENU ================");
        System.out.println("1. Tiếp nhận bệnh nhân");
        System.out.println("2. Cập nhật chẩn đoán");
        System.out.println("3. Xuất viện");
        System.out.println("4. Sắp xếp danh sách bệnh nhân");
        System.out.println("5. Hiển thị danh sách bệnh nhân");
        System.out.println("6. Thoát");
        System.out.println("======================================");
        System.out.print("Chọn chức năng: ");
    }

    public static void main(String[] args) {

        while (true) {

            showMenu();

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    updateDiagnosis();
                    break;

                case 3:
                    removePatient();
                    break;

                case 4:
                    sortPatients();
                    break;

                case 5:
                    displayPatients();
                    break;

                case 6:
                    System.out.println("Thoát chương trình.");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }
}