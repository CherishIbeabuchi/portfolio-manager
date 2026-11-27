package com.pluralsight.finance;

public class House extends FixedAsset {

    private int yearBuilt;
    private int squareFeet;
    private int bedrooms;

    public House(double marketValue, String name, int yearBuilt, int squareFeet, int bedrooms) {
        super(name, marketValue);
        this.bedrooms = bedrooms;
        this.squareFeet = squareFeet;
        this.yearBuilt = yearBuilt;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public int getSquareFeet() {
        return squareFeet;
    }

    public int getYearBuilt() {
        return yearBuilt;
    }
    @Override
    public double getValue() {

        return getMarketValue();

    }
}
