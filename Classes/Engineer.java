package Classes;


public class Engineer extends Employee{
   private String field;
    public Engineer(int ID, String name, double salary, String field){
       super(ID, name, salary);
       this.field=field;
   }
   @Override
    public String toString(){
       return super.toString() + " | Mühendis (" + field + ")";
   }
}
