package org.example;

import java.util.*;

public class Test4 {

    //you are given an array of strings representing book titles.
    // Sort the titles alphabetically, but ignore the articles "a", "an", and "the" at the beginning of the titles when comparing them.
    // Example: Input:["The Lord of the Rings", "A Game of Thrones", "Ancillary Justice", "1984"]

    public static void main(String[] args) {

        String[] input = new String[]{"The Lord of the Rings", "A Game of Thrones", "Ancillary Justice", "1984"};

        Map<String, String> refMap = new TreeMap<>();
        String[] result = new String[input.length];

        for(int i=0; i<input.length; i++){
            String [] word= input[i].split(" ");
            int p1=0;
            if(word[0].equalsIgnoreCase("the") ||
                    word[0].equalsIgnoreCase("a") ||
                    word[0].equalsIgnoreCase("an")){
                p1 = 1;
            }
            StringBuilder str = new StringBuilder();
            while(p1< word.length){
                str.append(word[p1++]);
            }

            refMap.put(str.toString(), input[i]);
        }

        int i =0;
        for(Map.Entry<String, String> entry : refMap.entrySet()){
            result[i++] = entry.getValue();
        }


        Arrays.stream(result).forEach(System.out::println);


        //intList.streams().filter(num -> num%2 == 0).map(num -> num*2).mapToInt().average();
    }

}

