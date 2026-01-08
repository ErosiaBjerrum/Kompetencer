public class Skill {
    private String name;
    private int skillLevel;

    public Skill(String name, int skillLevel) {

        if (skillLevel > 10 || skillLevel < 1) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.skillLevel = skillLevel;
    }

    public String getName() {
        return name;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    @Override
    public String toString() {
        return "Skill: " + name + " | Level: " + skillLevel;
    }

    public void setSkillLevel(int skill) {
        this.skillLevel = skillLevel;
    }
}