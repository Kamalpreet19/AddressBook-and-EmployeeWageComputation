public class CompEmpWage {
    String companyName;
    int workingDays;
    int workingHours;
    int wagePerHour;
    int totalWage;

    public CompEmpWage(String companyName, int workingDays, int workingHours, int wagePerHour) {
        this.companyName = companyName;
        this.workingDays = workingDays;
        this.workingHours = workingHours;
        this.wagePerHour = wagePerHour;
        this.totalWage = 0;
    }

    public void setTotalWage(int totalWage) {
        this.totalWage = totalWage;
    }

    public String toString() {
        return "Company: " + companyName + " | Total Wage: " + totalWage;
    }
}
