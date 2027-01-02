// //Problem 14. Find pair with target sum 
// // Task: Given an integer list and target T, determine whether any two different positions contain values summing to T. 
// // Constraints: 1 ≤ N ≤ 2×10^5; values and T fit in 32-bit signed integers. 
// // Input: N, N integers, T 
// // Output: YES or NO 
// // Sample input 5 
// // 2 7 11 4 1 
// // 9 
// // Sample output YES

import java.util.ArrayList;
import java.util.Scanner;

public class Problem14 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            int num = sc.nextInt();
            list.add(num);
        }
        int target = sc.nextInt();
        int count = 0;
        for(int i=0;i<n-1;i++){
           for(int j=i+1;j<n;j++){
            if(i!=j){
                int sum = list.get(i)+list.get(j);
                if(sum == target){
                    count++;
                }     
            }
        }
    }
    if(count > 0)
        System.out.println("Yes");
    else
        System.out.println("No");
    }
}
