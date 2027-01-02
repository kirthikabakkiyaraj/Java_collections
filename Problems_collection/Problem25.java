//Problem 25. Find duplicate records by email Task: Each record contains a user ID and email. Normalize email to lowercase. Print email addresses associated with at least two records, in lexicographical order. Constraints: 1 ≤ N ≤ 10^5; email length ≤ 100; IDs are unique. Input: N lines: ID email Output: Duplicate emails, one per line; NONE if absent 
// Sample input 
// 4 
// u1 A@x.com 
// u2 b@x.com 
// u3 a@x.com 
// u4 c@x.com 
// Sample output a@x.com Suggested focus: TreeMap, HashMap

import java.util.*;

public class Problem25 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TreeMap<String, Integer> map = new TreeMap<>();
        for(int i=0;i<n;i++) {
            String id = sc.next();
            String email = sc.next().toLowerCase();

            map.put(email,map.getOrDefault(email, 0)+1);
        }
        int count = 0;
        for(String email : map.keySet()) {
            if(map.get(email) >= 2) {
                System.out.println(email);
                count++;
            }
        }
        if(count == 0) {
            System.out.println("NONE");
        }
    }
}