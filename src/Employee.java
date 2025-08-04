public class Employee {
    private String name;
    private String designation;
    private Double salary;
    private String dob;
    private String address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void displayEmployeeDetails(){
        System.out.println("Name of the Employee: "+name);
        System.out.println("Designation of the Employee: "+designation);
        System.out.println("Salary of the Employee: "+salary);
        System.out.println("Date of Birth of the Employee: "+dob);
        System.out.println("Address of the Employee: "+address);

    }

    public void printEmployeeNameNTimes(int noOfTimes){
        int n=1;
        while(n<=noOfTimes){
            System.out.println("Name : "+name);
            n++;
        }
    }
}
