package university;

import java.util.ArrayList;
import java.util.List;

public class University {
    public String name;
    public List<Faculty> faculties = new ArrayList<>();

    public University(String name) { this.name = name; }

    public void addFaculty(Faculty f) { faculties.add(f); }
    public void printInfo() {
        System.out.println("=== University: " + name + " | faculties=" + faculties.size() +
            " | employees=" + Employee.counter + " ===");
        for (Faculty f : faculties) {
            f.printInfo();
            for (Institute i : f.institutes) i.printInfo();
        }
    }
}