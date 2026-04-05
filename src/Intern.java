    // คลาส Intern สืบทอดจาก Employee
    // ใช้แทนพนักงานฝึกงานที่มีเงื่อนไขเงินเดือนต่างจากพนักงานทั่วไป
    public class Intern extends Employee {

        // Constructor รับค่า ชื่อ นามสกุล และเงินเดือนพื้นฐาน
        public Intern(String firstname, String lastname, double salary) {
            super(firstname, lastname, salary); // เรียก constructor ของ Employee
        }

        // Override method การคำนวณเงินเดือน
        @Override
        public double calSalary() {

            // - มีการหักเงินถ้ามาสาย (Penalty)

            // เรียก method getPenalty() จากคลาสแม่ (Employee)
            double penalty = getPenalty();

            // เงินเดือนสุดท้าย = เงินเดือนพื้นฐาน - ค่าปรับ
            return salary - penalty;
        }

        // Override toString เพื่อใช้แสดงข้อมูลพนักงานในรูปแบบ String
        @Override
        public String toString() {
            return "Intern{" +
                    "firstname='" + firstname + '\'' +   // ชื่อ
                    ", lastname='" + lastname + '\'' +   // นามสกุล
                        ", salary=" + salary +               // เงินเดือนพื้นฐาน
                    '}';
        }
    }
