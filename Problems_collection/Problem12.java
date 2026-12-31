//Problem 12. Find the first non-repeating character 
// Task: Given a lowercase string, print the first character whose total frequency is one. 
// Print -1 if none exists. 
// Constraints: 1 ≤ string length ≤ 10^5; lowercase letters. 
// Input: One string Output: One character or -1 
// Sample input swiss 
// Sample output w

import java.util.HashMap;
import java.util.Scanner;

public class Problem12 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        HashMap<Character,Integer> map = new HashMap<>();
        char []ch1 = str.toCharArray();
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            map.put(ch,map.getOrDefault(ch, 0)+1);
        }
        for(char c : ch1){
            if(map.get(c) == 1){
                System.out.println(c);
                break;
            }
        }

    }
}
