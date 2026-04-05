    /*
     * -------------------------
     * ระบบจัดการพนักงาน
     * - Inheritance (Employee → Programmer, Manager, etc.)
     * - Polymorphism (calSalary override)
     * - Encapsulation (getter/setter)
     *
     * Features:
     * - Add / Delete / Search / Sort / Filter
     * - Check-in / Check-out system
     * - OT & Penalty calculation
     * - Save / Load / Export CSV
     * - Logging system
     */
    import javax.swing.*;
    import javax.swing.table.DefaultTableModel;
    import java.awt.event.*;
    import java.util.ArrayList;
    import java.io.*;
    // Main GUI class สำหรับระบบจัดการพนักงาน
    public class GUI {
        // เก็บข้อมูลพนักงานทั้งหมด
        static ArrayList<Employee> empList = new ArrayList<>();

        public static void main(String[] args) {

            JFrame frame = new JFrame("Employee System");
            frame.setSize(700, 550);
            frame.setLayout(null);

            // ===== Labels =====
            // ใช้แสดงข้อความกำกับ input ต่าง ๆ
            JLabel l1 = new JLabel("First Name:");
            l1.setBounds(20, 20, 100, 25);
            frame.add(l1);

            JLabel l2 = new JLabel("Last Name:");
            l2.setBounds(180, 20, 100, 25);
            frame.add(l2);

            JLabel l3 = new JLabel("Salary:");
            l3.setBounds(340, 20, 100, 25);
            frame.add(l3);

            JLabel l4 = new JLabel("Type:");
            l4.setBounds(500, 20, 100, 25);
            frame.add(l4);

            JLabel l5 = new JLabel("Check-in:");
            l5.setBounds(20, 60, 120, 25);
            frame.add(l5);

            JLabel l6 = new JLabel("Check-out:");
            l6.setBounds(180, 60, 140, 25);
            frame.add(l6);

            JLabel l7 = new JLabel("Extra:");
            l7.setBounds(360, 60, 120, 25);
            frame.add(l7);

            // ===== Fields =====
            // รับข้อมูลจากผู้ใช้ เช่น ชื่อ เงินเดือน และค่าพิเศษ (OT/Bonus/Commission)
            JTextField fname = new JTextField();
            fname.setBounds(100, 20, 70, 25);
            frame.add(fname);

            JTextField lname = new JTextField();
            lname.setBounds(260, 20, 70, 25);
            frame.add(lname);

            JTextField salary = new JTextField();
            salary.setBounds(400, 20, 80, 25);
            frame.add(salary);

            String[] types = {"Programmer", "SalesMan", "Manager", "Intern", "Designer"};
            JComboBox<String> typeBox = new JComboBox<>(types);
            typeBox.setBounds(550, 20, 120, 25);
            frame.add(typeBox);

            JTextField extra = new JTextField();
            extra.setBounds(400, 60, 80, 25);
            frame.add(extra);

            // ===== Time ComboBox =====
            // ใช้เลือกเวลาเข้า-ออก (ชั่วโมง + นาที)
            // ป้องกัน user พิมพ์ผิด และเพิ่มความแม่นยำ
            String[] hours = new String[24];
            for(int i = 0; i < 24; i++){
                hours[i] = String.format("%02d", i);
            }

            String[] minutes = {"00","15","30","45"};

            JComboBox<String> inHour = new JComboBox<>(hours);
            inHour.setBounds(90, 60, 50, 25);
            frame.add(inHour);

            JComboBox<String> inMin = new JComboBox<>(minutes);
            inMin.setBounds(140, 60, 50, 25);
            frame.add(inMin);

            JComboBox<String> outHour = new JComboBox<>(hours);
            outHour.setBounds(260, 60, 50, 25);
            frame.add(outHour);

            JComboBox<String> outMin = new JComboBox<>(minutes);
            outMin.setBounds(310, 60, 50, 25);
            frame.add(outMin);

            // default time
            // เวลาเข้างานปกติ 9:00 โมงเช้า และออก 18:00 โมงเย็น
            inHour.setSelectedItem("09");
            outHour.setSelectedItem("18");
            // ===== Action: Add Employee =====
            JButton addBtn = new JButton("Add Employee");
            addBtn.setBounds(500, 60, 150, 30);
            frame.add(addBtn);

            // ===== Table =====
            // ใช้แสดงข้อมูลพนักงานทั้งหมดในรูปแบบตาราง
            // มี Name, Type, เวลาเข้า-ออก และเงินเดือนสุดท้าย
            String[] columns = {"Name", "Type", "CheckIn", "CheckOut", "Final Salary"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            JTable table = new JTable(model);

            JScrollPane sp = new JScrollPane(table);
            sp.setBounds(20, 120, 650, 350);
            frame.add(sp);

            // ===== Dynamic Label =====
            // เปลี่ยน label "Extra" ตามประเภทพนักงาน
            // เช่น Programmer = OT, SalesMan = Commission
            typeBox.addActionListener(e -> {
                String type = (String) typeBox.getSelectedItem();

                switch (type) {
                    case "Programmer":
                        l7.setText("OT:");
                        break;
                    case "SalesMan":
                        l7.setText("Commission:");
                        break;
                    case "Manager":
                        l7.setText("Bonus:");
                        break;
                    case "Designer":
                        l7.setText("Project Fee:");
                        break;
                    default:
                        l7.setText("Extra:");
                }
            });

            // ===== Action =====
            addBtn.addActionListener(e -> {
                try {
                    String f = fname.getText();
                    String l = lname.getText();
                    double sal = salary.getText().isEmpty() ? 0 : Double.parseDouble(salary.getText());
                    double ex = extra.getText().isEmpty() ? 0 : Double.parseDouble(extra.getText());

                    int inH = Integer.parseInt((String) inHour.getSelectedItem());
                    int inM = Integer.parseInt((String) inMin.getSelectedItem());

                    int outH = Integer.parseInt((String) outHour.getSelectedItem());
                    int outM = Integer.parseInt((String) outMin.getSelectedItem());

                    double in = inH + (inM / 60.0);
                    double out = outH + (outM / 60.0);

                    Employee emp;
                    String type = (String) typeBox.getSelectedItem();

                    switch (type) {
                        case "Programmer":
                            emp = new Programmer(f, l, sal, new String[]{"Java"}, ex);
                            break;
                        case "SalesMan":
                            emp = new SalesMan(f, l, sal, ex);
                            break;
                        case "Manager":
                            emp = new Manager(f, l, sal, ex);
                            break;
                        case "Intern":
                            emp = new Intern(f, l, sal);
                            break;
                        default:
                            emp = new Designer(f, l, sal, ex);
                    }

                    emp.checkIn(in);
                    emp.checkOut(out);

                    empList.add(emp);

                    model.addRow(new Object[]{
                            f + " " + l,
                            type,
                            String.format("%02d:%02d", inH, inM),
                            String.format("%02d:%02d", outH, outM),
                            emp.getSalary()
                    });

                    // clear form
                    fname.setText("");
                    lname.setText("");
                    salary.setText("");
                    extra.setText("");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid Input!");
                }
            });
            // ค้นหาพนักงานจากชื่อ
            // ถ้าพบจะ highlight แถวใน Table
            JTextField searchField = new JTextField();
            searchField.setBounds(20, 480, 150, 30);
            frame.add(searchField);

            JButton searchBtn = new JButton("Search");
            searchBtn.setBounds(180, 480, 100, 30);
            frame.add(searchBtn);
            searchBtn.addActionListener(e -> {
                String keyword = searchField.getText().toLowerCase();

                boolean found = false;

                for(int i = 0; i < model.getRowCount(); i++){
                    String name = model.getValueAt(i,0).toString().toLowerCase();

                    if(name.contains(keyword)){
                        table.setRowSelectionInterval(i, i);
                        found = true;
                        break;
                    }
                }

                if(!found){
                    JOptionPane.showMessageDialog(frame, "Not found!");
                }
            });
            // ===== Save + Log =====
            // บันทึกข้อมูลพนักงานลงไฟล์ employees.txt
            // และบันทึก log การใช้งานลง log.txt
            // เพื่อใช้ตรวจสอบย้อนหลัง
            JButton saveBtn = new JButton("Save");
            saveBtn.setBounds(300, 480, 100, 30);
            frame.add(saveBtn);
            saveBtn.addActionListener(e -> {
                try {
                    // ===== Save Data =====
                    PrintWriter pw = new PrintWriter(new FileWriter("employees.txt"));

                    for(Employee emp : empList){
                        pw.println(emp.toString());
                    }
                    pw.close();

                    // ===== Log Usage =====
                    PrintWriter log = new PrintWriter(new FileWriter("log.txt", true));

                    log.println("=== SAVE ACTION ===");
                    log.println("Total Employees: " + empList.size());

                    for(Employee emp : empList){
                        log.println(emp.toString());
                    }

                    log.println("Time: " + new java.util.Date());
                    log.println("------------------------");

                    log.close();

                    JOptionPane.showMessageDialog(frame, "Saved successfully!");

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
            // ===== Summary =====
            // คำนวณเงินเดือนรวม และค่าเฉลี่ยของพนักงานทั้งหมด
            JButton summaryBtn = new JButton("Summary");
            summaryBtn.setBounds(530, 480, 120, 30);
            frame.add(summaryBtn);

            summaryBtn.addActionListener(e -> {
                double total = 0;

                for(Employee emp : empList){
                    total += emp.getSalary();
                }

                double avg = empList.size() > 0 ? total / empList.size() : 0;

                JOptionPane.showMessageDialog(frame,
                        "Total Salary: " + total +
                                "\nAverage Salary: " + avg);
            });
            // ===== Load =====
            // โหลดข้อมูลจากไฟล์ employees.txt
            // แล้วแสดงใน Table
            JButton loadBtn = new JButton("Load");
            loadBtn.setBounds(420, 480, 100, 30);
            frame.add(loadBtn);

            loadBtn.addActionListener(e -> {
                try {
                    BufferedReader br = new BufferedReader(new FileReader("employees.txt"));
                    String line;

                    model.setRowCount(0); // clear table

                    while((line = br.readLine()) != null){
                        model.addRow(new Object[]{line});
                    }

                    br.close();
                } catch(Exception ex){
                    ex.printStackTrace();
                }
            });
            // ===== Detail =====
            // แสดงรายละเอียดพนักงานแบบเต็ม (ใช้ method getDetail())
            JButton detailBtn = new JButton("Detail");
            detailBtn.setBounds(20, 520, 100, 30);
            frame.add(detailBtn);

            detailBtn.addActionListener(e -> {
                int row = table.getSelectedRow();
                if(row != -1){
                    Employee emp = empList.get(row);
                    JOptionPane.showMessageDialog(frame, emp.getDetail());
                } else {
                    JOptionPane.showMessageDialog(frame, "Select a row!");
                }
            });
            // ===== Delete =====
            // ลบพนักงานที่เลือกออกจากระบบ
            // ทั้งใน ArrayList และ Table
            JButton deleteBtn = new JButton("Delete");
            deleteBtn.setBounds(130, 520, 100, 30);
            frame.add(deleteBtn);

            deleteBtn.addActionListener(e -> {
                int row = table.getSelectedRow();
                if(row != -1){
                    empList.remove(row);
                    model.removeRow(row);
                } else {
                    JOptionPane.showMessageDialog(frame, "Select a row!");
                }
            });
            // ===== Top Salary =====
            // ค้นหาพนักงานที่มีเงินเดือนสูงสุด
            // โดยใช้การวนลูปเปรียบเทียบ
            JButton topBtn = new JButton("Top Salary");
            topBtn.setBounds(240, 520, 120, 30);
            frame.add(topBtn);

            topBtn.addActionListener(e -> {
                if(empList.size() == 0) return;

                Employee top = empList.get(0);

                for(Employee emp : empList){
                    if(emp.getSalary() > top.getSalary()){
                        top = emp;
                    }
                }

                JOptionPane.showMessageDialog(frame, top.getDetail());
            });
            // ===== COUNT EMPLOYEE =====
            // แสดงจำนวนพนักงานทั้งหมดในระบบ
            JButton countBtn = new JButton("Count");
            countBtn.setBounds(370, 520, 100, 30);
            frame.add(countBtn);

            countBtn.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame,
                        "Total Employees: " + empList.size());
            });

            // ===== CLEAR ALL =====
            // ลบข้อมูลทั้งหมด (มี confirmation dialog ก่อนลบ)
            JButton clearBtn = new JButton("Clear All");
            clearBtn.setBounds(480, 520, 120, 30);
            frame.add(clearBtn);

            clearBtn.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(frame,
                        "Are you sure to clear all data?");

                if(confirm == JOptionPane.YES_OPTION){
                    empList.clear();
                    model.setRowCount(0);
                }
            });
            // ===== FILTER PROGRAMMER =====
            // แสดงเฉพาะพนักงานประเภท Programmer
            // ใช้ instanceof (OOP concept)
            JButton filterBtn = new JButton("Show Programmer");
            filterBtn.setBounds(20, 560, 160, 30);
            frame.add(filterBtn);

            filterBtn.addActionListener(e -> {
                model.setRowCount(0);

                for(Employee emp : empList){
                    if(emp instanceof Programmer){
                        model.addRow(new Object[]{
                                emp.getFirstname() + " " + emp.getLastname(),
                                "Programmer",
                                "",
                                "",
                                emp.getSalary()
                        });
                    }
                }
            });


    // ===== SORT SALARY =====
    // เรียงลำดับพนักงานตามเงินเดือน (มาก → น้อย)
    // ใช้ lambda expression
            JButton sortBtn = new JButton("Sort Salary");
            sortBtn.setBounds(190, 560, 130, 30);
            frame.add(sortBtn);

            sortBtn.addActionListener(e -> {
                empList.sort((a,b) -> Double.compare(b.getSalary(), a.getSalary()));

                model.setRowCount(0);

                for(Employee emp : empList){
                    model.addRow(new Object[]{
                            emp.getFirstname() + " " + emp.getLastname(),
                            emp.getClass().getSimpleName(),
                            "",
                            "",
                            emp.getSalary()
                    });
                }
            });
            // ===== EXPORT CSV =====
            // ส่งออกข้อมูลพนักงานเป็นไฟล์ .csv
            // ใช้สำหรับเปิดใน Excel ได้
            JButton exportBtn = new JButton("Export CSV");
            exportBtn.setBounds(330, 560, 130, 30);
            frame.add(exportBtn);

            exportBtn.addActionListener(e -> {
                try {
                    PrintWriter pw = new PrintWriter("data.csv");

                    pw.println("Name,Type,Salary");

                    for(Employee emp : empList){
                        pw.println(
                                emp.getFirstname() + " " + emp.getLastname() + "," +
                                        emp.getClass().getSimpleName() + "," +
                                        emp.getSalary()
                        );
                    }

                    pw.close();

                    JOptionPane.showMessageDialog(frame, "Exported to CSV!");

                } catch(Exception ex){
                    ex.printStackTrace();
                }
            });

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

        }
    }