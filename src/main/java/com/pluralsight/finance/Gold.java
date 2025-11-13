package com.pluralsight.finance;

public abstract class Gold extends FixedAsset {
    public Gold(String name, double marketValue) {
        super(name, marketValue);
    }

    public abstract double getValue();

}
