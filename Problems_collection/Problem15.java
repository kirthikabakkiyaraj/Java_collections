//Problem 15. Top K frequent numbers 
// Task: Print the K most frequent numbers. Sort by frequency descending; break ties by numeric value ascending. 
// Constraints: 1 ≤ N ≤ 10^5; 1 ≤ K ≤ number of distinct values; values fit in 32-bit signed integers.
//  Input: N, N integers, K 
// Output: K numbers in required order 
// Sample input 8
// 4 4 1 1 1 2 2 3 
// 2 
// Sample output 1 2

import java.util.*;
public class Problem15 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        HashMap<Integer,Integer> map = new HashMap<>();
        TreeSet<Integer> tree = new TreeSet<>();
        int max = 0;
        int val = 0;
        for(int ele : arr){
            map.put(ele,map.getOrDefault(ele, 0)+1);
        }
        for(int ele : arr){
            if(map.get(ele)>=2){
                tree.add(ele);
            }
        }
        System.out.println(tree);
    }
}
