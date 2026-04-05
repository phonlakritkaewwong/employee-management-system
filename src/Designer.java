    // คลาส Designer สืบทอดจาก Employee
// ใช้แทนพนักงานสายออกแบบที่มีรายได้เพิ่มจากค่าโปรเจกต์ (Project Fee)
public class Designer extends Employee {

    double projectFee; // ค่าตอบแทนจากโปรเจกต์เพิ่มเติม

    // Constructor สำหรับกำหนดค่าเริ่มต้น
    // รับค่า ชื่อ นามสกุล เงินเดือนพื้นฐาน และค่าโปรเจกต์
    public Designer(String firstname, String lastname, double salary, double projectFee) {
        super(firstname, lastname, salary); // เรียก constructor ของ Employee
        this.projectFee = projectFee;       // กำหนดค่า project fee
    }

    // Override method การคำนวณเงินเดือน
    @Override
    public double calSalary() {

        // เงินเดือนพื้นฐาน + OT/หักสาย (จากคลาสแม่) + ค่าโปรเจกต์
        return super.calSalary() + projectFee;
    }

    // Getter สำหรับเรียกดูค่า project fee
    public double getProjectFee() {
        return projectFee;
    }

    // Setter สำหรับแก้ไขค่า project fee
    public void setProjectFee(double projectFee) {
        this.projectFee = projectFee;
    }

    // Override toString เพื่อแสดงข้อมูลของ Designer
    @Override
    public String toString() {
        return "Designer{" +
                "firstname='" + firstname + '\'' +   // ชื่อ
                ", lastname='" + lastname + '\'' +   // นามสกุล
                ", salary=" + salary +               // เงินเดือนพื้นฐาน
                ", projectFee=" + projectFee +       // ค่าโปรเจกต์
                '}';
    }
}
