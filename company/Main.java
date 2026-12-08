package company;

import Classes.*;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[100];
        employees[0] = new Engineer(100, "Ahmet", 70000, "Mechanical Engineering");
        employees[1] = new Manager(200, "Osman", 2000000, "CEO");
        employees[2] = new Janitor(300, "Mehmet", 30000, "A2");
        employees[3] = new HR(400, "Sude", 50000, "Türkiye");
        employees[4] = new Engineer(500, "Cemre", 80000, "Computer Engineering");

        SwingUtilities.invokeLater(() -> new UI(employees).setVisible(true));
    }
}