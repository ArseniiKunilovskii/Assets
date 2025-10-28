package com.pluralsight;

public class Vehicle extends Asset {
    private String makeModel;
    private int year;
    private int odometer;

    @Override
    public double getValue(){
        double value = 0;
        if(year<=3){
            value = getOriginalCost() - getOriginalCost()*0.03*year;
        }
        else if(year <= 6){
            value = getOriginalCost() - getOriginalCost()*0.06*year;
        }
        else if (year<=10){
            value = getOriginalCost() - getOriginalCost()*0.08*year;
        }
        else {
            value = 1000;
        }
        if(!(makeModel.equalsIgnoreCase("Honda")||makeModel.equalsIgnoreCase("Toyota"))){
            if(odometer>=100000){
                value = value*0.75;
            }
        }
        return value;
    }

    public Vehicle() {
    }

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
}
