package Classes;


public class Manager extends Employee{
   private String position;
    public Manager(int ID, String name, double salary, String room){
       super(ID, name, salary);
       this.position=position;
   }
    @Override
    public String toString(){
       return super.toString() + " | Management (" + position + ")";
   }
}
