package com.pluralsight;

import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {
        ArrayList<Asset> assets = new ArrayList<Asset>();

        assets.add(new House("Inherited Magical House", "1649", 0, "Narnia", 3, 7800, 26000));
        assets.add(new House("Mansion", "03-25-2023", 2500000, "Las Vegas, NV", 4, 12000, 23000));
        assets.add(new Vehicle("Toretto Car", "1994", 9300, "Dodge Charger", 2018, 133984));
        assets.add(new Vehicle("O'Conner Car", "2001", 36900, "Toyota Supra", 2022, 3400));

        for (Asset asset : assets) {
            System.out.println(" ");
            System.out.println("Description: " + asset.getDescription());
            System.out.println("Date Acquired: " +  asset.getDateAcquired());
            System.out.println("Original cost: $" + asset.getOriginalCost());
            System.out.println("Current value: $" + asset.getValue());

            if (asset instanceof House) {
                System.out.println("Address: " + ((House) asset).getAddress());
            } else if (asset instanceof Vehicle) {
                System.out.println("Year: " + ((Vehicle) asset).getYear());
                System.out.println("Make/Model: " + ((Vehicle) asset).getMakeModel());
            }
        }
    }


































}
