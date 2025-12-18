package com.mobileplane;


public class BestMobilePlan {

    public void printPlanDetails(int day, int evening, int weekend) {
   
        double costA = 0.0;
        int freeA = 100;
        if (day > freeA) {
            costA += (day - freeA) * 0.25;
        }
        costA += evening * 0.15;
        costA += weekend * 0.20;

        double costB = 0.0;
        int freeB = 250;
        if (day > freeB) {
            costB += (day - freeB) * 0.45;
        }
        costB += evening * 0.35;
        costB += weekend * 0.25;

        System.out.printf("Plan A costs %.2f%n", costA);
        System.out.printf("Plan B costs %.2f%n", costB);

        if (costA < costB) {
            System.out.println("Plan A is cheapest");
        } else if (costB < costA) {
            System.out.println("Plan B is cheapest");
        } else {
            System.out.println("Plan A and B are the same price");
        }
    }
}

