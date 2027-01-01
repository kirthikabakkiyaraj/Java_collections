//Problem 26. Schedule tasks by priority 
// Task: Each task has an ID and priority. Repeatedly process the highest-priority task; for equal priority, process the smallest ID first. Print processing order. 
// Constraints: 1 ≤ N ≤ 10^5; IDs unique; 0 ≤ priority ≤ 10^9. 
// Input: N lines: ID priority 
// Output: Task IDs in processing order 
// Sample input 4 
// T3 5 
// T1 8 
// T2 8 
// T4 2 
// Sample output T1 T2 T3 T4

import java.util.HashMap;
import java.util.Scanner;

public class Problem26 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            String str = sc.nextLine();
            int num = sc.nextInt();
            map.put(str, num);
        }
        for(String s : map){
            map.sort(s);
        }
    }
}
