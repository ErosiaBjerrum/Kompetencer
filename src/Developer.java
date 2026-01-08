import java.util.ArrayList;

public class Developer {
    private String name;
    private ArrayList<Skill> skills;

    public Developer(String name, ArrayList<Skill> skills) {
        this.name = name;
        this.skills = skills;
    }

    public void addSkill(Skill skill) {
        for (Skill s : skills) {
            if (s.getName().equals(skill.getName())) {
                System.out.println("The skill " + skill.getName() + " already exists.\n");
            return;
            }
        }
        skills.add(skill);
    }

    public void printDevInfo() {
        if (skills.isEmpty()) {
            System.out.println(name + " does not have any skills yet.\n");
        } else {
            System.out.println(getName() + ": " + getSkills());
            System.out.println("");
        }
    }

    public void updateSkillLevel(String skillName, int skillLevel) {
        for (Skill skill : skills) {
            if (skillName.equals(skill.getName())) {
                System.out.println("Skill level " + skill.getName() + " was changed from "
                        + skill.getSkillLevel() + " to " + skillLevel + "\n");
                skill.setSkillLevel(skillLevel);
            }
        }
    }

    public String getName() {
        return name;
    }

    public ArrayList<Skill> getSkills() {
        return skills;
    }

}