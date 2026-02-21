public class EmpWageBuilderImpl implements EmplWageBuilder {
    private CompanyEmpWage[] companyArray;
    private int companyCount;

    public EmpWageBuilderImpl(int size) {
        companyArray = new CompanyEmpWage[size];
        companyCount = 0;
    }

    public void addCompany(String companyName, int workingDays, int workingHours, int wagePerHour) {
        companyArray[companyCount++] =
                new CompanyEmpWage(companyName, workingDays, workingHours, wagePerHour);
    }

    public void computeWages() {
        for (int i = 0; i < companyCount; i++) {
            CompanyEmpWage company = companyArray[i];
            int totalWage = calculateWage(company);
            company.setTotalWage(totalWage);
        }
    }

    private int calculateWage(CompanyEmpWage company) {

        int fullDayHour = 8;
        int partTimeHour = 4;

        int totalHours = 0;
        int totalDays = 0;
        int totalWage = 0;

        while (totalHours < company.workingHours && totalDays < company.workingDays) {

            totalDays++;

            int attendance = (int) (Math.random() * 3);
            int dailyHours = 0;

            switch (attendance) {
                case 1:
                    dailyHours = fullDayHour;
                    break;
                case 2:
                    dailyHours = partTimeHour;
                    break;
                default:
                    dailyHours = 0;
            }

            totalHours += dailyHours;

            if (totalHours > company.workingHours) {
                totalHours = company.workingHours;
            }

            totalWage += dailyHours * company.wagePerHour;
        }

        return totalWage;
    }


    public void displayWages() {
        for (int i = 0; i < companyCount; i++) {
            System.out.println(companyArray[i]);
        }
    }
}
