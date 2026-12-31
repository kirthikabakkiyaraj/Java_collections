// Problem 1. Remove duplicates from a list
// Task: Read N integers and print each distinct value once, preserving the order of its first appearance.
// Constraints: 1 ≤ N ≤ 10^4; -10^9 ≤ value ≤ 10^9.
// Input: N followed by N integers
// Output: Distinct values in first-seen order

// Sample input
// 7
// 4 2 4 1 2 9 1
// Sample output
// 4 2 1 9

import java.util.*;
class Problem1{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for(int ele : arr){
            set.add(ele);
        }
        System.out.println(set);
    }
}