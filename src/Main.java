import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

    ArrayList <Skill> dev1skills = new ArrayList<>();
    Developer dev1 = new Developer("Erik", dev1skills);

    ArrayList <Skill> dev2skills = new ArrayList<>();
    Developer dev2 = new Developer("Josefine", dev2skills);

    ArrayList <Skill> dev3skills = new ArrayList<>();
    Developer dev3 = new Developer("Gunnar", dev3skills);

    try {
        dev1.addSkill(new Skill("Java", 6));
        dev1.addSkill(new Skill("SQL", 6));
        dev2.addSkill(new Skill("Java", 5));
        dev2.addSkill(new Skill("Linux", 10));
        dev3.addSkill(new Skill("Java", 8));
        dev3.addSkill(new Skill("Python", 5));

    } catch (IllegalArgumentException e) {
        System.out.println("Invalid skill level. You must choose 1-10.");
    }

    ArrayList<Developer> developers = new ArrayList<>();
    Team teamA = new Team("Big Dev Team", developers);
    teamA.addDeveloper(dev1);
    teamA.addDeveloper(dev2);
    teamA.addDeveloper(dev3);

    teamA.findDeveloper("Joseine");
    teamA.printTeamOverview();
    teamA.findBestDeveloperForSkill("Java");
    ArrayList<Skill> requirements = new ArrayList<>();
    requirements.add(new Skill("Java", 6));
    requirements.add(new Skill("SQL", 2));
    teamA.findDevelopersMeetingRequirements(requirements);

    }
}