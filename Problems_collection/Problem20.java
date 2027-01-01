//Problem 20. Merge two sorted lists 
// Task: Merge two non-decreasing integer lists into one non-decreasing list. Preserve duplicates. 
// Constraints: 0 ≤ N, M ≤ 10^5; values fit in 32-bit signed integers. 
// Input: N and A, then M and B 
// Output: Merged sorted sequence 
// Sample input 
// 4 
// 1 3 3 8 
// 3
// 2 3 9 
// Sample output 1 2 3 3 3 8 9

import java.util.ArrayList;
import java.util.Scanner;

public class Problem20 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            int a = sc.nextInt();
            list1.add(a);
        }
        int m = sc.nextInt();
        for(int i=0;i<m;i++){
            int b = sc.nextInt();
            list2.add(b);
        }
        list1.addAll(list2);
        list1.sort(null);
        for(int ele : list1){
            System.out.print(ele + " ");
        }

    }
}
