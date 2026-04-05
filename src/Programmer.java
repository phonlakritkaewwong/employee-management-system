import java.util.Arrays;

// คลาส Programmer สืบทอดจาก Employee
// ใช้แทนพนักงานสายโปรแกรมเมอร์ที่มี OT และมีทักษะด้านภาษาโปรแกรม
public class Programmer extends Employee {

    String[] progSkills; // เก็บทักษะการเขียนโปรแกรม เช่น Java, Python
    double OT;           // ค่าล่วงเวลา (Overtime)

    // Constructor สำหรับกำหนดค่าเริ่มต้น
    // รับค่า ชื่อ นามสกุล เงินเดือนพื้นฐาน ทักษะ และ OT
    public Programmer(String firstname, String lastname, double Salary, String[] progSkills, double OT) {
        super(firstname, lastname, Salary); // เรียก constructor ของ Employee
        this.progSkills = progSkills;       // กำหนด skill
        this.OT = OT;                       // กำหนดค่า OT
    }

    // Getter สำหรับดึงข้อมูล skill
    public String[] getProgSkills() {
        return progSkills;
    }

    // Setter สำหรับแก้ไข skill
    public void setProgSkills(String[] progSkills) {
        this.progSkills = progSkills;
    }

    // Getter สำหรับดึงค่า OT
    public double getOT() {
        return OT;
    }

    // Setter สำหรับแก้ไขค่า OT
    public void setOT(double OT) {
        this.OT = OT;
    }

    // Override method การคำนวณเงินเดือน
    @Override
    public double calSalary() {

        // เงินเดือนพื้นฐาน + OT จากเวลา + OT พิเศษ (field นี้)

        return super.calSalary() + OT;
    }

    // Override toString สำหรับแสดงข้อมูล Programmer
    @Override
    public String toString() {
        return "Programmer{" +
                "firstname='" + firstname + '\'' +       // ชื่อ
                ", lastname='" + lastname + '\'' +       // นามสกุล
                ", progSkills=" + Arrays.toString(progSkills) + // skill ทั้งหมด
                    ", OT=" + OT +                       // ค่า OT
                        ", salary=" + salary +           // เงินเดือนพื้นฐาน
                '}';
    }
}
