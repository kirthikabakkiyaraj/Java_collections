//Problem 17. Find the longest consecutive sequence 
// Task: Given an unsorted integer array, find the length of the longest run of consecutive integer values. The values need not be adjacent in the array. 
// Constraints: 0 ≤ N ≤ 10^5; values fit in 32-bit signed integers. 
// Input: N followed by N integers 
// Output: Length of longest consecutive run; 0 for empty input 
// Sample input 7 
// 100 4 200 1 3 2 2 
// Sample output 4

import java.util.ArrayList;
import java.util.*;
import java.util.Scanner;

class Problem17{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TreeSet<Integer> list = new TreeSet<>();
        for(int i=0;i<n;i++){
            int num = sc.nextInt();
            list.add(num);
        }
        int count = 0;
        for(int i=0;i<n-1;i++){
            if(list.get(i) == (list.get(i+1)-1)){
                count++;
                System.out.println(count);
            }
            else{
                count = 0;
            }
        }
    }
}