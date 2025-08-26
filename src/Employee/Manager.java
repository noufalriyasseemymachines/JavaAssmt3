package Employee;

public class Manager extends Employee{
    private int experience;
    public Manager(String name,double salary,int experience){
        super(name,salary);
        this.experience=experience;
    }
    public void managerDetails(){
        System.out.println(name + " is our manager and he has "+experience +" years of experience");
    }
}
