package com.pluralsight.finance;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {

    // Stores the portfolio name
    private String name;
    private String owner;   // Stores the portfolio owner
    private List<Valuable> assets;  // Stores all the valuables in the portfolio

    // Constructor used to create a portfolio
    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
        this.assets = new ArrayList<>();

    }
    // Returns the lists of assets
    public List<Valuable> getAssets() {
        return assets;
    }
    // Returns the portfolio name
    public String getName() {
        return name;
    }
    // Returns the portfolio owner
    public String getOwner() {
        return owner;
    }
    // Adds a valuable item to the portfolio
    public void add(Valuable theAsset) {
        assets.add(theAsset);

    }
    // Calculates the total value of all assets
    public double getValue() {

        double total = 0;
        // Loop through each asset and it's value
        for (Valuable myAsset : assets) {
            total += myAsset.getValue();
        }
        return total;

    }
    // Finds the asset with the highest value
    public Valuable getMostValuable() {

        //Return -- if the portfolio is empty
        if(assets.isEmpty()) {
            return null;
        }
        Valuable highestAssest = assets.get(0);

        //Search / loop through the portfolio for a lowest value asset
        for (Valuable thatAsset : assets) {
            if (thatAsset.getValue() > highestAssest.getValue()) {
                highestAssest = thatAsset;
            }
        }
        return highestAssest;

    }
     // Finds the asset with the lowest value
    public Valuable getLeastValuable() {

        // Return -- if the portfolio is empty
        if(assets.isEmpty()) {
            return null;
        }

        Valuable lowestAsset = assets.get(0);

        //Search / loop through the portfolio for a lowest value asset
        for (Valuable thatAsset : assets) {
            if (thatAsset.getValue() < lowestAsset.getValue()) {
                lowestAsset = thatAsset;
            }
        }
        return lowestAsset;

    }
}