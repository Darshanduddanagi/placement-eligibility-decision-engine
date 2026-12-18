public class Candidate {
    
    private String name;
    private double percentage;
    private int backlog;
    private int graduationYear;
    private String[] skills;
    public Candidate(String name, double percentage, int backlog, int graduationYear, String[] skills) {
        this.name = name;
        this.percentage = percentage;
        this.backlog = backlog;
        this.graduationYear = graduationYear;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public double getPercentage() {
        return percentage;
    }

    public int getBacklogs() {
        return backlog;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public String[] getSkills() {
        return skills;
    }
    
    public boolean hasSkills(String requiredSkill) {
        for(int i = 0; i < skills.length; i++) {
            if(skills[i].equalsIgnoreCase(requiredSkill)) {
                return true;
            }
        }
        return false;
    }
}
