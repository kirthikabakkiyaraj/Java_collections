// Problem 6. Check whether two strings are anagrams 
// Task: Read two lowercase strings and determine whether they contain exactly the same characters with the same frequencies. 
// Constraints: 1 ≤ length of each string ≤ 10^5; 
// lowercase English letters only. 
// Input: Two strings 
// Output: YES or NO Sample input listen silent Sample output YES
import java.util.*;
public class Problem6 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();

        char []ch1 = str1.toCharArray();
        char []ch2 = str2.toCharArray();
        
        for(char ch : ch1){
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }

        for(char ch : ch2){
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        if(map1.equals(map2))
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}


    
