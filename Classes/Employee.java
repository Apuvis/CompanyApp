package Classes;

public class Employee {
    public int ID;
    public String name;
    public double salary;
   
    
    public Employee(int ID, String name, double salary){
        this.ID=ID;
        this.salary=salary;
        this.name=name;   
    }
    
    public double getSalary(){
        return salary;
    }
    public int getId(){
        return ID;
    }
    public String getName(){
        return name;
    }
    
    public void getInfo(){
        System.out.println(this);   
    }
    
    
    @Override       
    public String toString(){
        return "[" + ID + "] " + name + " | Maaş: " + String.format("%.2f", salary);
    }
    
}                                   
