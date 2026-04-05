public class Employee implements pay {

    String firstname, lastname;
    double salary;

    double checkInTime;
    double checkOutTime;

    public Employee() {
        firstname = "unknown";
        lastname = "unknown";
        salary = 0.0;
    }

    public Employee(String firstname, String lastname, double salary) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.salary = salary;
    }

    public void checkIn(double time) {
        this.checkInTime = time;
    }

    public void checkOut(double time) {
        this.checkOutTime = time;
    }

    public double getOT(){
        if(checkOutTime > 18){
            return (checkOutTime - 18) * 100;
        }
        return 0;
    }

    public double getPenalty(){
        if(checkInTime > 9){
            return (checkInTime - 9) * 50;
        }
        return 0;
    }
    public double calculateAttendance() {
        return getOT() - getPenalty();
    }
    public double calSalary() {
        return salary + calculateAttendance();
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    public String getFullName(){
        return firstname + " " + lastname;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(double checkInTime) {
        this.checkInTime = checkInTime;
    }

    public double getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(int checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    @Override
    public double getSalary() {
        return calSalary();
    }
    public String getDetail(){
        return firstname + " " + lastname +
                " | Salary: " + salary +
                " | CheckIn: " + checkInTime +
                " | CheckOut: " + checkOutTime +
                " | Final: " + getSalary();
    }
}
