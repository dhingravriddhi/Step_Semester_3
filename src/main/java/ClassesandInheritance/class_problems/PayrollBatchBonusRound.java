package main.java.ClassesandInheritance.class_problems;
class Employee {
    String empId;
    double salary;

    // Constructor with field/parameter name clash
    public Employee(String empId, double salary) {
        this.empId = empId;
        this.salary = salary;
    }

    // Parameter name intentionally same as field
    public void raiseSalary(double salary) {
        this.salary = this.salary + salary;
    }

    public void printSalary() {
        System.out.println(empId + " | Final Salary: Rs " + salary);
    }
}

public class PayrollBatchBonusRound {
    public static void main(String[] args) {

        Employee[] employees = {
            new Employee("E-101", 40000),
            new Employee("E-102", 55000),
            new Employee("E-103", 62000),
            new Employee("E-104", 48000)
        };

        for (Employee employee : employees) {
            employee.raiseSalary(5000);
            employee.printSalary();
        }
    }
}