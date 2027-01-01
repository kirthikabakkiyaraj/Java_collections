//Problem 18. Check subset relation 
// Task: Given lists A and B, determine whether every distinct value in B occurs in A. Repeated values in B do not require repeated copies in A. 
// Constraints: 1 ≤ N, M ≤ 10^5; values fit in 32-bit signed integers. 
// Input: N and A, then M and B 
// Output: YES or NO 
// Sample input 
// 5 
// 1 2 3 4 5 
// 3 
// 2 4 5 
// Sample output YES

import java.util.*;

public class Problem18 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        for(int i=0;i<n;i++){
            int a = sc.nextInt();
            set1.add(a);        }
        int m = sc.nextInt();
        int []arr2 = new int[m];
        for(int i=0;i<m;i++){
            int b = sc.nextInt();
            set2.add(b);
        }
        if(set1.retainAll(set2)){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
        
    }
}
