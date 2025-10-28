package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Asset> arrList = new ArrayList<>();
        House myPrimaryResidence = new House(
                "My House",
                "2018-05-15",
                450000.00,
                "123 Maple Street",
                1,
                2500,
                10000
        );

        House myVacationHome = new House(
                "Vacation Home",
                "2022-08-01",
                320000.00,
                "45 Ocean View Dr.",
                2,
                1500,
                5000
        );

        // 2. Instantiate Vehicle Assets (Requires at least 2)
        Vehicle myPersonalCar = new Vehicle(
                "My Car",
                "2020-09-20",
                35000.00,
                "Toyota Camry XSE",
                2,
                35000
        );

        Vehicle tomAutomobile = new Vehicle(
                "Tom's Truck",
                "2017-03-10",
                48000.00,
                "Ford F-150 Lariat",
                6,
                92000
        );

        arrList.add(myPrimaryResidence);
        arrList.add(myVacationHome);
        arrList.add(myPersonalCar);
        arrList.add(tomAutomobile);

        for(Asset asset: arrList){
            if(asset instanceof House){
                System.out.println("\nHouse ");
                System.out.println(((House) asset).getAddress());
            }
            else if(asset instanceof Vehicle){
                System.out.println(("\nVehicle"));
                System.out.println(((Vehicle) asset).getMakeModel());
            }
            System.out.println("Description: "+asset.getDescription() );
            System.out.println("Date: " + asset.getDateAcquired());
            System.out.println("Original cost: $" +asset.getOriginalCost());
            System.out.println("Real cost: $" + asset.getValue());
        }
    }
}
