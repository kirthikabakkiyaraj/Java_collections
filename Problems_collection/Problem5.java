// Problem 5. Common elements of two arrays
// Task: Print the distinct values that occur in both input arrays, preserving the order in which they first occur in the first array.
// Constraints: 1 ≤ N, M ≤ 10^4; values fit in 32-bit signed integers.
// Input: N and first list, then M and second list
// Output: Common distinct values in required order; print NONE if empty
// Sample input
// 6
// 4 2 4 1 7 2
// 4
// 2 9 4 2
// Sample output
// 4 2


import java.util.*;

public class Problem5 {
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int []arr1 = new int[n];
    for(int i=0;i<n;i++){
        arr1[i] = sc.nextInt();
    }
    int m = sc.nextInt();
    int []arr2 = new int[m];
    for(int i=0;i<m;i++){
        arr2[i] = sc.nextInt();
    } 
    LinkedHashSet<Integer> set1 = new LinkedHashSet<>();
    LinkedHashSet<Integer> set2 = new LinkedHashSet<>();

    for(int ele : arr1){
        set1.add(ele);
    }
    for(int ele : arr2){
        set2.add(ele);
    }
    set1.retainAll(set2);
    System.out.println("Common elements:");
    for(int num : set1){
        System.out.print(num + " ");
    }
    }
}
