//Problem 30. Find the smallest missing positive integer 
// Task: Given an unsorted list, find the smallest positive integer that does not occur in it. 
// Constraints: 0 ≤ N ≤ 2×10^5; values fit in 32-bit signed integers. 
// Input: N followed by N integers 
// Output: Smallest missing positive integer 
// Sample input 6 
// 3 4 -1 1 1 2 
// Sample output 5

import java.util.ArrayList;
import java.util.Scanner;

public class Problem30 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            int num = sc.nextInt();
            list.add(num);
        }
        list.sort(null);
        for(int i=0;i<n-1;i++){
            if(list.get(i)+1 != list.get(i+1)){
                System.out.println(list.get(i)+1);
            }
        }
    }
}
