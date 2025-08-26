import Account.SavingsAccount;
import Employee.Employee;
import Employee.Manager;
import Employee.Developer;
import Shape.Circle;
import Shape.Rectangle;


public class Main {

    public static void main(String[] args) {
            /*Assesment-3.1;
    Create a base class Employee with attributes name and salary. Derive two classes,
    Manager and Developer, from the Employee class.
    Ensure that the salary attribute is private and provide methods to access and modify it.*/

        Employee employee = new Employee("Kumar", 35000);
        employee.showPersonSalaryDetails();
        Manager manager = new Manager("Kishor", 50000, 12);
        manager.managerDetails();
        Developer developer = new Developer("Ramu", 60000, "Java");
        developer.developerDetails();

           /*Assesment 3.2;
            Create an abstract class Shape with abstract methods area and perimeter. Implement
            classes Circle and Rectangle that inherit from Shape. Provide different
            implementations for calculating the area and perimeter in each subclass*/

        Circle circle=new Circle(2);
        Rectangle rectangle=new Rectangle(10,5);
        System.out.println("area of the given circle is "+circle.area());
        System.out.println("perimeter of the given circle is "+circle.perimeter());
        System.out.println("area of the given rectangle is "+rectangle.area());
        System.out.println("perimeter of the given rectangle is "+rectangle.perimeter());

        /*
        Create an abstract class BankAccount with abstract methods getAccountBalance ,
        setAccountBalance. Implement a subclass to get the account balance and set account balance*/

        SavingsAccount savingsAccount=new SavingsAccount(200);
        System.out.println("your account balance is "+savingsAccount.getAccountBalance());
        savingsAccount.setAccountBalance(500);
        System.out.println("your new account balance set to "+savingsAccount.getAccountBalance() );
    }
}
