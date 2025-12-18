package com.mobileplane;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int daytime = sc.nextInt();
        int evening = sc.nextInt();
        int weekend = sc.nextInt();

        BestMobilePlan plan = new BestMobilePlan();
        plan.printPlanDetails(daytime, evening, weekend);
    }
}
