package Classes;

public class HR extends Employee{
   private String region;
    public HR(int ID, String name, double salary, String region){
       super(ID, name, salary);
       this.region=region;
   }
    @Override
    public String toString(){
       return super.toString() + " | HR (" + region + ")";
   }
}

