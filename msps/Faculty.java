package university;

import java.util.ArrayList;
import java.util.List;

public class Faculty {
    public String name;
    public Employee dean;                 
    public List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) { this.name = name; }

    public void addInstitute(Institute i) {
        institutes.add(i);
        i.faculty = this;
    }

    public void createCourse(String name, int id, float hours) {
    	System.out.println("Факультет создал курс: " + name);
    }

    public void printInfo() {
        System.out.println("Faculty: " + name + " | dean=" +
            (dean != null ? dean.name : "none") + " | institutes=" + institutes.size());
    }
}