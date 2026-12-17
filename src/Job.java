public class Job {
    private String company;
    private String role;
    private double minimumPercentage;
    private int maxBacklog;
    private int requiredGraduationYear;

    public Job(String company, String role, double minimumPercentage, int maxBacklog, int requiredGraduationYear) {
        this.company = company;
        this.role = role;
        this.minimumPercentage = minimumPercentage;
        this.maxBacklog = maxBacklog;
        this.requiredGraduationYear = requiredGraduationYear;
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


}
