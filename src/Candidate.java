public class Candidate {
    
    private String name;
    private double percentage;
    private int backlog;
    private int graduationYear;
    public Candidate(String name, double percentage, int backlog, int graduationYear) {
        this.name = name;
        this.percentage = percentage;
        this.backlog = backlog;
        this.graduationYear = graduationYear;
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

}
