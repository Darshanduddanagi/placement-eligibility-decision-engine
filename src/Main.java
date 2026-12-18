import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = scanner.next();
        double percentage = scanner.nextDouble();
        int backlogs = scanner.nextInt();
        int graduationYear = scanner.nextInt();
        
        int skillCount = scanner.nextInt();
        String skills[] = new String[skillCount];

        for(int i = 0; i < skillCount; i ++) {
            skills[i] = scanner.next();
        }

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear, skills);
        
        int jobCount = scanner.nextInt();
        Job[] jobs = new Job[jobCount];

        for(int i =0; i < jobCount; i++) {
            String company = scanner.next();
            String role = scanner.next();
            double minimumPercentage = scanner.nextDouble();
            int getMaximumBacklogs = scanner.nextInt();
            int requiredGraduationYear = scanner.nextInt();
            int requiredSkillCount = scanner.nextInt();
            String[] requiredSkills = new String[requiredSkillCount];
            for(int j = 0; j<requiredSkillCount; j++) {
                requiredSkills[j] = scanner.next();
            }
            jobs[i] = new Job(company, role, minimumPercentage, getMaximumBacklogs, requiredGraduationYear, requiredSkills);
        
        }
System.out.println("================================");
System.out.println();
        System.out.println("AVAILABLE JOBS");
        for(int i = 0; i < jobCount; i++) {
            System.out.println(i + 1  + ". " + jobs[i].getCompany() + " - " + jobs[i].getRole());
        }
        System.out.println();
        Job selectedJob = jobs[scanner.nextInt() - 1];

        System.out.println();
       System.out.println("================================");
       System.out.println("PLACEMENT ELIGIBILITY RESULT");
       System.out.println("================================");
       
        System.out.println("Candidate : " + candidate.getName());
        System.out.println("Company   : " + selectedJob.getCompany());
        System.out.println("Role      : " + selectedJob.getRole());
        System.out.println();
        
        EligibilityChecker e = new EligibilityChecker();
        boolean eligible = e.evaluate(candidate, selectedJob);
        System.out.println("Final Result    : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("================================");
       
        scanner.close();
    }
}