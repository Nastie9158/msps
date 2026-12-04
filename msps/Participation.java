package university;

public class Participation {
    public ResearchAssociate associate;
    public Project project;
    public int hours;

    public Participation(ResearchAssociate a, Project p, int hours) {
        this.associate = a; this.project = p; this.hours = hours;
    }
    public void printInfo() {
        System.out.println("  " + associate.name + " -> " + project.name + " : " + hours + " h");
    }
}