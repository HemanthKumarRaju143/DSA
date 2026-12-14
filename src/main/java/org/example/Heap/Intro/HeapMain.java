package org.example.Heap.Intro;

import java.util.ArrayList;

public class HeapMain {
    public static void main(String[] args) throws Exception {
        HeapAlgo<Integer> h = new HeapAlgo<>();

        h.insert(10);
        h.insert(20);
        h.insert(30);
        h.insert(1);

        ArrayList<Integer> res = h.display();
        System.out.println(res);
    }
}
