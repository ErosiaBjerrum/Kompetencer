import java.util.ArrayList;

public class Team {
    private String name;
    private ArrayList<Developer> developers;

    public Team(String name, ArrayList<Developer> developers) {
        this.name = name;
        this.developers = developers;
    }

    public void addDeveloper(Developer developer) {
        developers.add(developer);
    }

    public void removeDeveloper(Developer developer) {
        developers.remove(developer);
    }

    public void findDeveloper(String name) {
        boolean found = false;
        for (Developer dev : developers) {
            if (name.equals(dev.getName())) {
                found = true;
                System.out.println("Developer found. This is their info:");
                dev.printDevInfo();
            }
        }
        if (!found){
            System.out.println("Could not find developer '" + name + "'.\n");
        }
    }

    public void printTeamOverview() {
        System.out.println("=== TEAM OVERVIEW FOR: " + name + " ===\n");
        for (Developer dev : developers) {
            dev.printDevInfo();
        }
    }

    public void findBestDeveloperForSkill(String skillName) {
        Developer devWithHighestSkill = developers.get(0);
        int highestSkill = 0;
        for (Developer dev : developers) {
            for (Skill skill : dev.getSkills())
            {
                if (skillName.equals(skill.getName())) {
                    if (skill.getSkillLevel() > highestSkill) {
                        highestSkill = skill.getSkillLevel();
                        devWithHighestSkill = dev;
                    }
                }
            }
        }
        System.out.println(devWithHighestSkill.getName() + " has the highest skill level in " + skillName + ".\n");
    }

    public void findDevelopersMeetingRequirements(ArrayList<Skill> requirements) {
        for (Developer dev : developers) {
        boolean meetsReqs = true;
            for (Skill req : requirements) {
                boolean requirementMet = false;
                for (Skill devSkill : dev.getSkills()) {
                    if (devSkill.getName().equals(req.getName()) &&
                        devSkill.getSkillLevel() >= req.getSkillLevel()) {
                        requirementMet = true;
                    }
                }
                if (requirementMet == false) {
                    meetsReqs = false;
                }
            }
            if (meetsReqs) {
                System.out.println("Developer " + dev.getName() + " meets the requirements with " +
                                    requirements + "\n");
            }
        }
    }

    public void printDeveloperNames() {
        System.out.println("The team " + name + " has the following developers:");
        for (Developer d : developers) {
            System.out.println(d.getName());
        }
    }
}