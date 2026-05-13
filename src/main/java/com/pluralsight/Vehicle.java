package com.pluralsight;

import java.time.LocalDate;

public class Vehicle extends Asset{
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }
    @Override
    public double getValue() {

        double value = getOriginalCost();
        int currentYear = LocalDate.now().getYear();
        int vehicleAge = currentYear - year;

        if (vehicleAge <= 3) {
            value = value * 0.97;
        } else if (vehicleAge >= 4 && vehicleAge <= 6) {
            value = value * 0.94;
        } else if (vehicleAge >= 7 && vehicleAge <= 10) {
            value = value * 0.92;
        } else if (vehicleAge > 10) {
            value = value - 1000;
        }

        if (odometer > 100000) {
            if (makeModel.contains("Honda") || makeModel.contains("Toyota")) {
                value *= 1;
            } else {
                value *= 0.75;
            }
        }

        return value;
    }
}















