// Problem 3. Find the second largest distinct number
// Task: Given N integers, print the second largest distinct value. If it does not exist, print -1.
// Constraints: 1 ≤ N ≤ 10^5; values fit in 32-bit signed integers.
// Input: N followed by N integers
// Output: Second largest distinct value or -1
// Sample input
// 6
// 10 8 10 4 7 8
// Sample output
//8

import java.util.*;
public class Problem3 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        TreeSet<Integer> set = new TreeSet<>();
        for(int ele : arr){
            set.add(ele);
        }
        set.pollLast();
        System.out.println("Second largest : "+ set.last());
    }
}
