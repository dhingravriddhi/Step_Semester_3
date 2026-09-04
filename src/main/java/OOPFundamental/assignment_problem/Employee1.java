package main.java.OOPFundamental.assignment_problem;

class Employee1 {
    String empName;
    double salary;

    static String companyName =
        "Bright Horizon Technologies";

    static int employeeCount = 0;

    Employee1(String empName, double salary) {
        this.empName = empName;
        this.salary = salary;
        employeeCount++;
    }

    static void printCompanyInfo() {
        System.out.println(companyName);
        System.out.println("Employees on record: " + employeeCount);
    }

    public static void main(String[] args) {

        new Employee1("Divya", 65000);
        new Employee1("Arjun", 50000);
        new Employee1("Ravi", 55000);

        Employee1.printCompanyInfo();
    }
}