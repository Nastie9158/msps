package university;

import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    public List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void teach(Course c) {
        courses.add(c);
        c.lecturers.add(this);
    }

    public void assignToCourse(Course c) {
    	this.teach(c);
    	System.out.println("Преподаватель назначен на курс: " + c.name);
    }

    @Override public void printInfo() {
        System.out.println("[Lecturer] " + name + " | courses=" + courses.size());
    }
}