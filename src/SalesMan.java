// คลาส SalesMan สืบทอดจาก Employee
// ใช้แทนพนักงานฝ่ายขายที่มีรายได้เพิ่มจากค่าคอมมิชชั่น (Commission)
public class SalesMan extends Employee {

    double commission; // ค่าคอมมิชชั่นจากยอดขาย

    // Constructor สำหรับกำหนดค่าเริ่มต้น
    // รับค่า ชื่อ นามสกุล เงินเดือนพื้นฐาน และค่าคอมมิชชั่น
    public SalesMan(String firstname, String lastname, double Salary, double commission) {
        super(firstname, lastname, Salary); // เรียก constructor ของ Employee
        this.commission = commission;       // กำหนดค่า commission
    }

    // Override method การคำนวณเงินเดือน
    @Override
    public double calSalary() {

        // เงินเดือน SalesMan =
        // เงินเดือนพื้นฐาน + OT/หักสาย (จาก Employee) + ค่าคอมมิชชั่น

        return super.calSalary() + commission;
    }

    // Getter สำหรับดึงค่าคอมมิชชั่น
    public double getCommission() {
        return commission;
    }

    // Setter สำหรับแก้ไขค่าคอมมิชชั่น
    public void setCommission(double commission) {
        this.commission = commission;
    }

    // Override toString เพื่อแสดงข้อมูล SalesMan
    @Override
    public String toString() {
        return "SalesMan{" +
                    "firstname='" + firstname + '\'' +   // ชื่อ
                ", lastname='" + lastname + '\'' +   // นามสกุล
                ", commission=" + commission +       // ค่าคอมมิชชั่น
                ", salary=" + salary +               // เงินเดือนพื้นฐาน
                '}';
    }
}
