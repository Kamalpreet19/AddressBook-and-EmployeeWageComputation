public interface EmplWageBuilder {
    void addCompany(String companyName, int workingDays, int workingHours, int wagePerHour);
    void computeWages();
    void displayWages();
}
