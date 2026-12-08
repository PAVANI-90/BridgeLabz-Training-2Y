package com.gla.src.HashMapAndHashFunction;

public class CustomHashMap {
    static class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    static class HashMap {
        private int size = 10;
        private Node[] table = new Node[size];

        int hash(int key) {
            return key % size;
        }

        void put(int key, int value) {
            int index = hash(key);

            if (table[index] == null) {
                table[index] = new Node(key, value);
                return;
            }

            Node temp = table[index];

            while (true) {
                if (temp.key == key) {
                    temp.value = value;
                    return;
                }

                if (temp.next == null) {
                    break;
                }

                temp = temp.next;
            }

            temp.next = new Node(key, value);
        }

        int get(int key) {
            int index = hash(key);
            Node temp = table[index];

            while (temp != null) {
                if (temp.key == key) {
                    return temp.value;
                }
                temp = temp.next;
            }

            return -1;
        }

        void remove(int key) {
            int index = hash(key);
            Node temp = table[index];
            Node prev = null;

            while (temp != null) {
                if (temp.key == key) {
                    if (prev == null) {
                        table[index] = temp.next;
                    } else {
                        prev.next = temp.next;
                    }
                    return;
                }

                prev = temp;
                temp = temp.next;
            }
        }
    }

    public static void main(String[] args) {

        HashMap map = new HashMap();

        map.put(1, 100);
        map.put(2, 200);
        map.put(12, 1200);

        System.out.println("Key 1: " + map.get(1));
        System.out.println("Key 2: " + map.get(2));
        System.out.println("Key 12: " + map.get(12));

        map.remove(2);

        System.out.println("After Deletion:");
        System.out.println("Key 2: " + map.get(2));
    }
}
