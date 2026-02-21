package com.test;


public class Employee {
    protected String company;
    protected int RatePerHour;
    protected int TotalMaxWorkDays;
    protected int TotalMaxHours;

    public Employee(String company, int RatePerHour, int TotalMaxWorkDays, int TotalMaxHours) {
        this.company = company;
        this.RatePerHour = RatePerHour;
        this.TotalMaxWorkDays = TotalMaxWorkDays;
        this.TotalMaxHours = TotalMaxHours;
    }
}
