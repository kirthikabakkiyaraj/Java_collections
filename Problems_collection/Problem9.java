//Problem 9. Remove all occurrences of a value 
// Task: Read N integers and target X. 
// Print the list after removing every occurrence of X, preserving the order of remaining elements. 
// Constraints: 1 ≤ N ≤ 10^5; values fit in 32-bit signed integers. 
// Input: N, N integers, then X 
// Output: Remaining values or EMPTY 
// Sample input 
// 7 
// 2 5 2 8 2 9 5 
// 2 
// Sample output 5 8 9 5

import java.util.ArrayList;
import java.util.Scanner;

public class Problem9 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int x = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int ele : arr) {
            if (ele != x) {
                list.add(ele);
            }
        }
        System.out.println(list);

    }
}
