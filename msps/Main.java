package university;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        University uni = new University("ITMO University");

        Faculty fit = new Faculty("FIT");
        Institute isu = new Institute("ISU", "Kronverksky 49");
        Institute ivt = new Institute("IVT", "Lomonosova 9");
        fit.addInstitute(isu);
        fit.addInstitute(ivt);
        uni.addFaculty(fit);

        Employee dean = new AdministrativeEmployee(1001, "Ivanov I.I.", "ivanov@itmo.ru");
        fit.dean = dean;

        Lecturer lect = new Lecturer(2001, "Petrov P.P.", "petrov@itmo.ru", "AI");
        ResearchAssociate r1 = new ResearchAssociate(2002, "Sidorova A.A.", "sidorova@itmo.ru", "Robotics");

        isu.addStaff(lect);
        ivt.addStaff(r1);

        Course c = new Course("UML Modeling", 101, 4.0f);
        lect.teach(c);

        Project p = new Project("Smart Campus", new Date(1704067200000L), new Date(1735689600000L));
        lect.joinProject(p, 120);
        r1.joinProject(p, 60);

        uni.printInfo();
        System.out.println();
        c.printInfo();
        p.printInfo();
        for (Participation part : p.participations) part.printInfo();

        // простой ввод/вывод — требование шага 5
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter a course name to search: ");
        String query = sc.nextLine();
        System.out.println(c.name.equalsIgnoreCase(query)
                ? "Found: " + c.name + " (" + c.hours + " h/week)"
                : "Course '" + query + "' not found.");
        sc.close();
    }
}