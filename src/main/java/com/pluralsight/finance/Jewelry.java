package com.pluralsight.finance;

public class Jewelry extends FixedAsset{
    public Jewelry(String name, double marketValue) {
        super(name, marketValue);
    }
    private double karat;

    @Override
    public double getValue() {
        return 0;
    }
}
