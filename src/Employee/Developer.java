package Employee;

public class Developer extends Employee {
    private String programmingSkill;
    public Developer(String name,double salary,String programmingSkill){
        super(name,salary);
        this.programmingSkill=programmingSkill;
    }
    public void developerDetails(){
        System.out.println(name +" is a "+ programmingSkill + " developer and he has "+getSalary()+ " salary");
    }

}
