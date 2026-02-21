public class EmpWageManagerMultipleCo {
    public static void main(String[] args) {

        EmplWageBuilder builder = new EmpWageBuilderImpl(3);

        builder.addCompany("TCS", 20, 100, 100);
        builder.addCompany("Infosys", 25, 120, 110);
        builder.addCompany("Wipro", 18, 90, 120);

        builder.computeWages();
        builder.displayWages();
    }
}
