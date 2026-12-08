package com.gla.src.StackAndQueue;

public class CircularTour {
    static int findStart(int[] petrol, int[] distance) {
        int start = 0;
        int balance = 0;
        int deficit = 0;

        for (int i = 0; i < petrol.length; i++) {
            balance += petrol[i] - distance[i];

            if (balance < 0) {
                start = i + 1;
                deficit += balance;
                balance = 0;
            }
        }

        if (balance + deficit >= 0) {
            return start;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};

        int result = findStart(petrol, distance);

        if (result == -1) {
            System.out.println("No Circular Tour Possible");
        } else {
            System.out.println("Starting Pump Index: " + result);
        }
    }
}
