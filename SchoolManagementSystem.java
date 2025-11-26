//------------ SCHOOL MANAGEMENT SYSTEM PROJECT -----------------
// Mahmoud Faisal Al Ali 441018893
// Wadea Wesam Ezmirly 441008473

import java.util.*;

// Student hierarchy
abstract class Student {
    int studentId;
    String studentName;
    int classId;
    String section;
    int busId;

    Student(int studentId, String studentName, int classId, String section, int busId) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.classId = classId;
        this.section = section;
        this.busId = busId;
    }

    abstract void studentDetails();

    public void payFees() {
        System.out.println(studentName + " paid ");
    }
}

class PrimaryStudent extends Student {
    PrimaryStudent(int id, String name, int classId, String section, int busId) {
        super(id, name, classId, section, busId);
    }

    @Override
    void studentDetails() {
        System.out.println("Primary Student: " + studentName + ", Class: " + classId + ", Section: " + section);
    }
}

class HigherSecondaryStudent extends Student {
    HigherSecondaryStudent(int id, String name, int classId, String section, int busId) {
        super(id, name, classId, section, busId);
    }

    @Override
    void studentDetails() {
        System.out.println("Higher Secondary Student: " + studentName + ", Class: " + classId + ", Section: " + section);
    }
}

// Employee hierarchy
abstract class Employee {
    int employeeId;
    String employeeName;
    double salary;
    int departmentId;

    Employee(int id, String name, double salary, int departmentId) {
        this.employeeId = id;
        this.employeeName = name;
        this.salary = salary;
        this.departmentId = departmentId;
    }

    abstract void employeeDetails();

    public void checkIn() {
        System.out.println(employeeName + " checked in ");
    }

    public void receiveSalary() {
        System.out.println(employeeName + " received salary: " + salary);
    }
}

class Teacher extends Employee {
    Teacher(int id, String name, double salary, int deptId) {
        super(id, name, salary, deptId);
    }

    @Override
    void employeeDetails() {
        System.out.println("Name: " + employeeName + ", Salary: " + salary + ", ID: " + departmentId);
    }
}

class SupportStaff extends Employee {
    SupportStaff(int id, String name, double salary, int deptId) {
        super(id, name, salary, deptId);
    }

    @Override
    void employeeDetails() {
        System.out.println("Name: " + employeeName + ", Salary: " + salary + ", ID: " + departmentId);
    }
}

class Department {
    int departmentId;
    String departmentName;
    String inchargeName;
    List<String> memberList;

    Department(int id, String name, String incharge, List<String> members) {
        this.departmentId = id;
        this.departmentName = name;
        this.inchargeName = incharge;
        this.memberList = members;
    }

    public void departmentDetails() {
        System.out.println("Department: " + departmentName + ", Incharge: " + inchargeName);
        System.out.println("Members:");
        if (memberList != null && !memberList.isEmpty()) {
            for (String member : memberList) {
                System.out.println("- " + member);
            }
        } else {
            System.out.println("No one is available");
        }
    }
}

class Classroom {
    int classId;
    String className;
    int teacherId;
    int studentCount;

    Classroom(int id, String name, int teacherId, int studentCount) {
        this.classId = id;
        this.className = name;
        this.teacherId = teacherId;
        this.studentCount = studentCount;
    }

    public void classDetails() {
        System.out.println(" ID: " + classId + ", Name: " + className + ", Teacher ID: " + teacherId + ", Students: " + studentCount);
    }
}

class Lab {
    int labId;
    String labName;
    int inchargeId;

    Lab(int id, String name, int incharge) {
        this.labId = id;
        this.labName = name;
        this.inchargeId = incharge;
    }

    public void labDetails() {
        System.out.println("ID: " + labId + ", Name: " + labName + ", Incharge ID: " + inchargeId);
    }
}

class Bus {
    int busId;
    int driverId;
    List<String> areaList;
    String busNumber;
    int capacity;

    Bus(int id, int driverId, List<String> areas, String number, int capacity) {
        this.busId = id;
        this.driverId = driverId;
        this.areaList = areas;
        this.busNumber = number;
        this.capacity = capacity;
    }

    public void busDetails() {
        System.out.println("ID: " + busId + ", Number: " + busNumber + ", DriverID: " + driverId + ", Capacity: " + capacity);
        System.out.println("Areas: " + areaList);
    }

    public void showSeats() {
        System.out.println("Total seats: " + capacity);
    }
}

class Auditorium {
    int totalSeats;
    int seatsOccupied;
    String eventName, eventDate, eventTime;

    Auditorium(int seats) {
        this.totalSeats = seats;
        this.seatsOccupied = 0;
    }

    public void bookAuditorium(String eventName, String eventDate, String eventTime, int participants) {
        if (participants <= (totalSeats - seatsOccupied)) {
            this.eventName = eventName;
            this.eventDate = eventDate;
            this.eventTime = eventTime;
            this.seatsOccupied += participants;
            System.out.println("Booked");
        } else {
            System.out.println("Not available");
        }
    }

    public void eventDetails() {
        System.out.println("Event: " + eventName + " on " + eventDate + " at " + eventTime);
    }

    public void displaySeats() {
        System.out.println("Available seats: " + (totalSeats - seatsOccupied));
    }
}

class Playground {
    String area;
    int classId;

    Playground(String area, int classId) {
        this.area = area;
        this.classId = classId;
    }

    public boolean isOccupied() {
        return false;
    }

    public void playgroundDetails() {
        System.out.println("Playground Area: " + area + ", Assigned to Class: " + classId);
    }
}

class NoticeBoard {
    List<String> newsList = new ArrayList<>();
    String inchargeName;

    NoticeBoard(String incharge) {
        this.inchargeName = incharge;
    }

    public void display() {
        System.out.println("Notice Board (Incharge: " + inchargeName + "):");
        for (String news : newsList) {
            System.out.println("- " + news);
        }
    }

    public void addContent(String content) {
        newsList.add(content);
    }
}

class SchoolManagement {
    String schoolName, address, contactNumber, mediumOfStudy;
    Auditorium auditorium;
    Playground playground;
    NoticeBoard noticeBoard;
    List<Employee> employees = new ArrayList<>();
    List<Student> students = new ArrayList<>();
    List<Department> departments = new ArrayList<>();
    List<Classroom> classrooms = new ArrayList<>();
    List<Lab> labs = new ArrayList<>();
    List<Bus> buses = new ArrayList<>();

    public SchoolManagement(String name, String address, String contact, String medium) {
        this.schoolName = name;
        this.address = address;
        this.contactNumber = contact;
        this.mediumOfStudy = medium;
    }

    public void initialize(Auditorium auditorium, Playground playground, NoticeBoard noticeBoard,
                           List<Employee> employees, List<Student> students, List<Department> departments,
                           List<Classroom> classrooms, List<Lab> labs, List<Bus> buses) {
        this.auditorium = auditorium;
        this.playground = playground;
        this.noticeBoard = noticeBoard;
        this.employees = employees;
        this.students = students;
        this.departments = departments;
        this.classrooms = classrooms;
        this.labs = labs;
        this.buses = buses;
    }

    public void schoolDetails() {
        System.out.println("School: " + schoolName + ", Address: " + address + ", Contact: " + contactNumber + ", Medium: " + mediumOfStudy);
    }

    private void studentMenu(Scanner sc) {
        while (true) {
            System.out.println("--- Student Details ---");
            System.out.println("1. Show All Students");
            System.out.println("2. Show Primary Students");
            System.out.println("3. Show Higher Secondary Students");
            System.out.println("4. Add Student");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        for (Student s : students) {
                            s.studentDetails();
                        }
                    }
                    break;
                case 2:
                    boolean foundPrimary = false;
                    for (Student s : students) {
                        if (s instanceof PrimaryStudent) {
                            s.studentDetails();
                            foundPrimary = true;
                        }
                    }
                    if (!foundPrimary) System.out.println("No primary students available.");
                    break;
                case 3:
                    boolean foundHigher = false;
                    for (Student s : students) {
                        if (s instanceof HigherSecondaryStudent) {
                            s.studentDetails();
                            foundHigher = true;
                        }
                    }
                    if (!foundHigher) System.out.println("No higher secondary students available.");
                    break;
                case 4:
                    System.out.print("Enter Student Type (1 = Primary, 2 = Higher Secondary): ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Class ID: ");
                    int classId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Section: ");
                    String section = sc.nextLine();
                    System.out.print("Enter Bus ID: ");
                    int busId = sc.nextInt();
                    sc.nextLine();

                    if (type == 1) {
                        students.add(new PrimaryStudent(id, name, classId, section, busId));
                        System.out.println("Primary student added.");
                    } else if (type == 2) {
                        students.add(new HigherSecondaryStudent(id, name, classId, section, busId));
                        System.out.println("Higher secondary student added.");
                    } else {
                        System.out.println("Invalid student type.");
                    }
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    private void employeeMenu(Scanner sc) {
        while (true) {
            System.out.println("--- Employee Details ---");
            System.out.println("1. Show All Employees");
            System.out.println("2. Show Teachers");
            System.out.println("3. Show Support Staff");
            System.out.println("4. Add Employee");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (employees.isEmpty()) {
                        System.out.println("No employees available.");
                    } else {
                        for (Employee e : employees) {
                            e.employeeDetails();
                        }
                    }
                    break;
                case 2:
                    boolean foundTeacher = false;
                    for (Employee e : employees) {
                        if (e instanceof Teacher) {
                            e.employeeDetails();
                            foundTeacher = true;
                        }
                    }
                    if (!foundTeacher) System.out.println("No teachers available.");
                    break;
                case 3:
                    boolean foundSupport = false;
                    for (Employee e : employees) {
                        if (e instanceof SupportStaff) {
                            e.employeeDetails();
                            foundSupport = true;
                        }
                    }
                    if (!foundSupport) System.out.println("No support staff available.");
                    break;
                case 4:
                    System.out.print("Enter Employee Type (1 = Teacher, 2 = Support Staff): ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Department ID: ");
                    int deptId = sc.nextInt();
                    sc.nextLine();

                    if (type == 1) {
                        employees.add(new Teacher(id, name, salary, deptId));
                        System.out.println("Teacher added.");
                    } else if (type == 2) {
                        employees.add(new SupportStaff(id, name, salary, deptId));
                        System.out.println("Support Staff added.");
                    } else {
                        System.out.println("Invalid employee type.");
                    }
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    private void departmentMenu(Scanner sc) {
        while (true) {
            System.out.println("--- Department Details ---");
            System.out.println("1. Show Departments");
            System.out.println("2. Add Department");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (departments.isEmpty()) {
                        System.out.println("No departments available.");
                    } else {
                        for (Department d : departments) {
                            d.departmentDetails();
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter Department ID: ");
                    int deptId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Department Name: ");
                    String deptName = sc.nextLine();
                    System.out.print("Enter Incharge Name: ");
                    String incharge = sc.nextLine();
                    System.out.print("Enter number of members: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    List<String> members = new ArrayList<>();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter member " + (i + 1) + " name: ");
                        members.add(sc.nextLine());
                    }
                    departments.add(new Department(deptId, deptName, incharge, members));
                    System.out.println("Department added.");
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    private void classroomMenu(Scanner sc) {
        while (true) {
            System.out.println("--- Classroom Details ---");
            System.out.println("1. Show Classrooms");
            System.out.println("2. Add Classroom");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (classrooms.isEmpty()) {
                        System.out.println("No classrooms available.");
                    } else {
                        for (Classroom c : classrooms) {
                            c.classDetails();
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter Class ID: ");
                    int classId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Class Name: ");
                    String className = sc.nextLine();
                    System.out.print("Enter Teacher ID: ");
                    int teacherId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Count: ");
                    int studentCount = sc.nextInt();
                    sc.nextLine();

                    classrooms.add(new Classroom(classId, className, teacherId, studentCount));
                    System.out.println("Classroom added.");
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    private void labMenu(Scanner sc) {
        while (true) {
            System.out.println("--- Lab Details ---");
            System.out.println("1. Show Labs");
            System.out.println("2. Add Lab");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (labs.isEmpty()) {
                        System.out.println("No labs available.");
                    } else {
                        for (Lab l : labs) {
                            l.labDetails();
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter Lab ID: ");
                    int labId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Lab Name: ");
                    String labName = sc.nextLine();
                    System.out.print("Enter Incharge ID: ");
                    int inchargeId = sc.nextInt();
                    sc.nextLine();

                    labs.add(new Lab(labId, labName, inchargeId));
                    System.out.println("Lab added.");
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    private void busMenu(Scanner sc) {
        while (true) {
            System.out.println("--- Bus Details ---");
            System.out.println("1. Show Buses");
            System.out.println("2. Add Bus");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (buses.isEmpty()) {
                        System.out.println("No buses available.");
                    } else {
                        for (Bus b : buses) {
                            b.busDetails();
                            b.showSeats();
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter Bus ID: ");
                    int busId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Driver ID: ");
                    int driverId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Bus Number: ");
                    String busNumber = sc.nextLine();
                    System.out.print("Enter Bus Capacity: ");
                    int capacity = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter number of area stops: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    List<String> areas = new ArrayList<>();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter area " + (i + 1) + ": ");
                        areas.add(sc.nextLine());
                    }
                    buses.add(new Bus(busId, driverId, areas, busNumber, capacity));
                    System.out.println("Bus added.");
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    public void runSchool() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("--- School Management Details ---");
            System.out.println("1. Show School Details");
            System.out.println("2. Students");
            System.out.println("3. Employees");
            System.out.println("4. Departments");
            System.out.println("5. Classrooms");
            System.out.println("6. Labs");
            System.out.println("7. Buses");
            System.out.println("8. Notice Board");
            System.out.println("9. Auditorium");
            System.out.println("10. Playground");
            System.out.println("11. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    schoolDetails();
                    break;
                case 2:
                    studentMenu(sc);
                    break;
                case 3:
                    employeeMenu(sc);
                    break;
                case 4:
                    departmentMenu(sc);
                    break;
                case 5:
                    classroomMenu(sc);
                    break;
                case 6:
                    labMenu(sc);
                    break;
                case 7:
                    busMenu(sc);
                    break;
                case 8:
                    noticeBoard.display();
                    System.out.print("Add notice? (y/n): ");
                    if (sc.nextLine().equalsIgnoreCase("y")) {
                        System.out.print("Enter content: ");
                        noticeBoard.addContent(sc.nextLine());
                    }
                    break;
                case 9:
                    auditorium.eventDetails();
                    auditorium.displaySeats();
                    break;
                case 10:
                    playground.playgroundDetails();
                    System.out.println("Occupied: " + playground.isOccupied());
                    break;
                case 11:
                    System.out.println("Exiting program.");
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }
}

public class SchoolManagementSystem {
    public static void main(String[] args) {
        Auditorium auditorium = new Auditorium(100);
        Playground playground = new Playground("University Ground", 1000);
        NoticeBoard noticeBoard = new NoticeBoard("Mahmoud");

        List<Employee> employees = new ArrayList<>();
        employees.add(new Teacher(1, "Mahmoud", 15000, 10));
        employees.add(new SupportStaff(2, "Wadea", 13000, 11));

        List<Student> students = new ArrayList<>();
        students.add(new PrimaryStudent(1001, "Mahmoud", 101, "A", 501));
        students.add(new HigherSecondaryStudent(1002, "Wadea", 102, "B", 502));

        List<Department> departments = new ArrayList<>();
        departments.add(new Department(1, "OOP", "Dr. ABDUL LATIF", Arrays.asList("Mahmoud", "Wadea")));
        departments.add(new Department(2, "Math", "Dr. IZHAR", Arrays.asList("Dr. BASSAM")));

        List<Classroom> classrooms = new ArrayList<>();
        classrooms.add(new Classroom(101, "Class 5", 1, 30));
        classrooms.add(new Classroom(102, "Class 11", 2, 25));

        List<Lab> labs = new ArrayList<>();
        labs.add(new Lab(301, "OOP Lab", 1));

        List<Bus> buses = new ArrayList<>();
        buses.add(new Bus(501, 201, Arrays.asList("Area1", "Area2"), "BUS501", 40));
        buses.add(new Bus(502, 202, Arrays.asList("Area3", "Area4"), "BUS502", 35));

        SchoolManagement school = new SchoolManagement("AL-HIKMAH INTERNATIONAL SCHOOL", "RIYADH(KSA)", "123456", "English");
        school.initialize(auditorium, playground, noticeBoard, employees, students, departments, classrooms, labs, buses);
        school.runSchool();
    }
}