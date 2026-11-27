package com.pluralsight.finance;

public abstract class FixedAsset implements Valuable{

    //? The name of the asset
    private String name;

    //? The current market value of the asset
    private double marketValue;

    //* The constructor
    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    public double getMarketValue() {
        return marketValue;
    }

    public String getName() {
        return name;
    }

    @Override
    public double getValue() {
        return marketValue;
    }
}
