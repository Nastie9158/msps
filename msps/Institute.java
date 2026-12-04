package university;

import java.util.ArrayList;
import java.util.List;

public class Institute {
    public String name;
    public String address;
    public Faculty faculty;                       // обратная связь (композиция)
    public List<ResearchAssociate> staff = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }
    public void addStaff(ResearchAssociate r) {
        staff.add(r);
        r.institutes.add(this);
    }
    public void printInfo() {
        System.out.println("  Institute: " + name + " @ " + address + " | staff=" + staff.size());
    }
}