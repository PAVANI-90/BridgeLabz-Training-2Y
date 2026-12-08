package com.gla.src.HashMapAndHashFunction;

import java.util.HashSet;

public class PairWithGivenSum {
    static void findPair(int[] arr, int target) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            int diff = target - num;

            if (set.contains(diff)) {
                System.out.println("Pair Found: " + diff + " " + num);
                return;
            }

            set.add(num);
        }

        System.out.println("Pair Not Found");
    }

    public static void main(String[] args) {
        int[] arr = {8, 7, 2, 5, 3, 1};
        int target = 10;

        findPair(arr, target);
    }
}
