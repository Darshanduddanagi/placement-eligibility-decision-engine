public class Job {
    private String company;
    private String role;
    private double minimumPercentage;
    private int maxBacklog;
    private int requiredGraduationYear;
    private String[] requiredSkills;

    public Job(String company, String role, double minimumPercentage, int maxBacklog, int requiredGraduationYear, String[] requiredSkills) {
        this.company = company;
        this.role = role;
        this.minimumPercentage = minimumPercentage;
        this.maxBacklog = maxBacklog;
        this.requiredGraduationYear = requiredGraduationYear;
        this.requiredSkills = requiredSkills;
    }

    public String getCompany() {
        return company;
    }

    public String getRole() {
        return role;
    }

    public double getMinimumPercentage() {
        return minimumPercentage;
    }

    public int getMaximumBacklogs() {
        return maxBacklog;
    }

    public int getRequiredGraduationYear() {
        return requiredGraduationYear;
    }

    public String[] getRequiredSkills() {
        return requiredSkills;
    }
}
