package university;

import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    public String fieldOfStudy;
    public List<Institute> institutes = new ArrayList<>();
    public List<Project> projects = new ArrayList<>();
    public List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public void joinProject(Project p, int hours) {
        projects.add(p);
        p.participants.add(this);
        participations.add(new Participation(this, p, hours));
    }

    @Override public void printInfo() {
        System.out.println("[Research] " + name + " | field=" + fieldOfStudy);
    }
}