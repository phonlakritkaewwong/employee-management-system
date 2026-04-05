        // คลาส Manager สืบทอดจาก Employee
    // ใช้แทนพนักงานระดับผู้จัดการที่มีโบนัส (Bonus) เพิ่มจากเงินเดือน
    public class Manager extends Employee {

        double bonus; // โบนัสประจำตำแหน่ง

        // Constructor สำหรับกำหนดค่าเริ่มต้น
        // รับค่า ชื่อ นามสกุล เงินเดือนพื้นฐาน และโบนัส
        public Manager(String firstname, String lastname, double salary, double bonus) {
            super(firstname, lastname, salary); // เรียก constructor ของ Employee
            this.bonus = bonus;                 // กำหนดค่าโบนัส
        }

        // Getter สำหรับดึงค่าโบนัส
        public double getBonus() {
            return bonus;
        }

        // Setter สำหรับแก้ไขค่าโบนัส
        public void setBonus(double bonus) {
            this.bonus = bonus;
        }

        // Override method การคำนวณเงินเดือน
        @Override
        public double calSalary() {

            // เงินเดือน Manager =
            // เงินเดือนพื้นฐาน + OT/หักสาย (จาก Employee) + โบนัส

            return super.calSalary() + bonus;
        }

        // Override toString เพื่อแสดงข้อมูล Manager
        @Override
        public String toString() {
            return "Manager{" +
                    "firstname='" + firstname + '\'' +   // ชื่อ
                    ", lastname='" + lastname + '\'' +   // นามสกุล
                    ", salary=" + salary +               // เงินเดือนพื้นฐาน
                    ", bonus=" + bonus +                 // โบนัส
                    '}';
        }
    }
