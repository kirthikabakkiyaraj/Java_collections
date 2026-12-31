// Problem 2. Count element frequency
// Task: Read N integers and print the frequency of each distinct number in the order it first appears.
// Constraints: 1 ≤ N ≤ 10^4; -10^6 ≤ value ≤ 10^6.
// Input: N followed by N integers
// Output: Each distinct value and its count, one per line
// Sample input
// 6
// 5 2 5 3 2 5
// Sample output
// 5 3
// 2 2
// 3 1

import java.util.*;
class Main{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        LinkedHashMap<Integer,Integer> map = new LinkedHashMap<>();
        for(int ele : arr){
            map.put(ele,map.getOrDefault(ele, 0)+1);
        }
        System.out.println(map);

    }
}