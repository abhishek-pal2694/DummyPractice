package org.example;


import java.util.HashMap;
import java.util.Map;

/*Longest Substring Without Repeating Characters
Given a string s, find the length of the longest substring without repeating characters.

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3.


Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.


Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.*/
public class Test3 {

    public static void main(String[] args) {
        System.out.println(longestSub("abcabcbb"));
    }

    public static int longestSub(String input){
        int first = 0;
        int maxCount = 0;
        int counter = 0;
        Map<Character,Integer> refMap = new HashMap<>();
        while(first<input.length()){
            char c = input.charAt(first);
            refMap.put(c, refMap.getOrDefault(c,0) + 1);

            if(refMap.get(c) <= 1){
                first++;
                counter++;
            } else{
                first++;
                counter = 0;
                refMap = new HashMap<>();
            }
            maxCount = Math.max(maxCount, counter);
        }
        return maxCount;
    }
}
