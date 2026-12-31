// Problem 7. Find the most frequent number 
// Task: Print the number with the highest frequency. 
// If multiple numbers tie, print the one whose first occurrence is earliest. 
// Constraints: 1 ≤ N ≤ 10^5; values fit in 32-bit signed integers. 
// Input: N followed by N integers 
// Output: One integer 
// Sample input 
// 8 
// 3 5 3 2 5 5 2 3 
// Sample output 3
import java.util.*;
public class Problem7 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        int max = 0;
        int val = 0;
        for(int ele : arr){
            map.put(ele,map.getOrDefault(ele, 0)+1);
        }
        for(int ele : arr){
            if(map.get(ele)> max){
                max = map.get(ele);
                val = ele;
            }
        }
        System.out.println(val);
    }
}
