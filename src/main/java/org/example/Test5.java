package org.example;


import java.util.ArrayList;
import java.util.List;

//int[] arr1 = {1, 3, 8, 12, 15, 21, 42, 49, 99};
//int[] arr2 = {5, 7, 10, 20, 51, 80, 91};
public class Test5 {

    public static void main(String[] args) {

        int[] arr1 = {1, 3, 8, 12, 15, 21, 42, 49, 99};
        int[] arr2 = {5, 7, 10, 20, 51, 80, 91};

        int p1 = 0;
        int p2 = 0;

        List<Integer> oddResult = new ArrayList<>();
        List<Integer> evenResult = new ArrayList<>();

        while(p1<arr1.length && p2<arr2.length){
            if(arr1[p1]<arr2[p2]){
                if(arr1[p1]%2==0){
                    evenResult.add(arr1[p1]);
                }else{
                    oddResult.add(arr1[p1]);
                }
                p1++;
            }else{
                if(arr2[p2]%2==0){
                    evenResult.add(arr2[p2]);
                }else{
                    oddResult.add(arr2[p2]);
                }
                p2++;
            }
        }

        while(p1< arr1.length){
            if(arr1[p1]%2==0){
                evenResult.add(arr1[p1]);
            }else{
                oddResult.add(arr1[p1]);
            }
            p1++;
        }

        while(p2< arr2.length){
            if(arr2[p2]%2==0){
                evenResult.add(arr2[p2]);
            }else{
                oddResult.add(arr2[p2]);
            }
            p2++;
        }

        System.out.println(oddResult);
        System.out.println(evenResult);

    }

}
