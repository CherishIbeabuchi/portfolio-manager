package com.pluralsight.finance;

public class Jewerly extends FixedAsset {

    private double karat;

    public Jewerly(double marketValue, String name, double karat) {
        super(marketValue, name);
        this.karat = karat;
    }

    public double getKarat() {
        return karat;
    }

    public void setKarat(double karat) {
        this.karat = karat;
    }

    @Override
    public double getValue() {
        return getMarketValue() * (karat/24);
    }
}
