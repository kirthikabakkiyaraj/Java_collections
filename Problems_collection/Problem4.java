// Problem 4. Merge two lists
// Task: Read two integer lists and print one list containing all elements of the first followed by all elements of the second.
// Constraints: 1 ≤ N, M ≤ 10^4; values fit in 32-bit signed integers.
// Input: N, N integers, M, M integers
// Output: Merged sequence
// Sample input
// 3
// 1 3 5
// 2
// 2 4
// Sample output
// 1 3 5 2 4

import java.util.*;
public class Problem4 {
    public static  void main(String []args){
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
    ArrayList<Integer> list1 = new ArrayList<>();     
    ArrayList<Integer> list2 = new ArrayList<>();   
    for(int ele : arr1){
        list1.add(ele);
    }   
    for(int ele : arr2){
        list2.add(ele);
    }
    list1.addAll(list2);
    System.out.println(list1);
    }
}
