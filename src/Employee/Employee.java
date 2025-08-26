package Employee;

public class Employee {
    protected String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return this.salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            System.out.println("Salary must be grater than zero");
        } else {
            this.salary = salary;
        }

    }

    public void showPersonSalaryDetails() {
        System.out.println("salary of " + name + " is " + salary);
    }
}
