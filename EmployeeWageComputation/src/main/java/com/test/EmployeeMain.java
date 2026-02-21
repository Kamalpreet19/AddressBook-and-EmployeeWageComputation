package com.test;

public class EmployeeMain {
    public static void main(String[] args) {

        Empwagebuilder Blinkit = new WageSystem("Blinkit", 20, 20, 100);
        Blinkit.cal_wage();
        Blinkit.PrintDetails();
        Empwagebuilder Amazon = new WageSystem("Amazon", 30, 10, 80);
        Amazon.cal_wage();
        Amazon.PrintDetails();
    }
}
