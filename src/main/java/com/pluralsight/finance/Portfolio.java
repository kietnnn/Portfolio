package com.pluralsight.finance;

import java.util.ArrayList;

public class Portfolio  implements Valuable{
    private String name;
    private String owner;
    private ArrayList<Valuable> assets;

    public double getValue() {
        return 0;
    }
}
