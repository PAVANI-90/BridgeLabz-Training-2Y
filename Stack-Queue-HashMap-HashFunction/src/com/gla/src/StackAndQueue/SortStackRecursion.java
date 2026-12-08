package com.gla.src.StackAndQueue;

import java.util.Stack;

public class SortStackRecursion {
    static void sort(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            int temp = stack.pop();
            sort(stack);
            insert(stack, temp);
        }
    }

    static void insert(Stack<Integer> stack, int data) {
        if (stack.isEmpty() || stack.peek() <= data) {
            stack.push(data);
            return;
        }

        int temp = stack.pop();
        insert(stack, data);
        stack.push(temp);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(30);
        stack.push(10);
        stack.push(50);
        stack.push(20);
        stack.push(40);

        System.out.println("Before Sorting: " + stack);

        sort(stack);

        System.out.println("After Sorting: " + stack);
    }
}
