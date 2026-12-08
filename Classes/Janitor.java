package Classes;


public class Janitor extends Employee{
   private String room;
    public Janitor(int ID, String name, double salary, String room){
       super(ID, name, salary);
       this.room=room;
   }
   @Override
    public String toString(){
       return super.toString() + " | Janitor (" + room + ")";
   }
}
