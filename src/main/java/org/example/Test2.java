package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class Test2 {

    public static void main(String[] args) {
//        backTracking(0,3);
        int[] input = new int[]{4,8,5,3,1,2};
        List<Integer> sortedList = new ArrayList<>();
//        PriorityQueue<Integer> intList = new PriorityQueue<>();
//        int i =0;
//        while(i<input.length){
//            intList.add(input[i++]);
//        }
//        System.out.println(intList);
//        while(!intList.isEmpty()) {
//            sortedList.add(intList.poll());
//        }

        Heap<Integer> heap = new Heap<>();
        for(int i: input){
            heap.insert(i);
        }
        System.out.println(heap);
        try {
            System.out.println("heap sort: "+heap.heapSort());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        System.out.println("sorted list: "+sortedList);

    }

//    public static void backTracking(int i, int n){
//        if(i>n){
//            return;
//        }
//        backTracking(i+1,n);
//        System.out.println(i);
//    }
}
