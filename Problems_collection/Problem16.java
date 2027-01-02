//Problem 16. Validate balanced brackets 
// Task: Given a string containing only (), [] and {}, determine whether brackets are correctly matched and nested. 
// Constraints: 1 ≤ string length ≤ 10^5. 
// Input: One bracket string 
// Output: VALID or INVALID 
// Sample input {[()]} 
// Sample output VALID

import java.util.ArrayList;
import java.util.Scanner;

public class Problem16 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char []ch = str.toCharArray();
        ArrayList<Character> list = new ArrayList<>();
        for(char c: ch){
            list.add(c);
        }
        int sqr = 0;
        int par = 0;
        int curl = 0;
        for(char c : ch){
            if(c == '['){
                sqr++;
            }
            if(c == '('){
                par++;
            }
            if(c == '{'){
                curl++;
            }
            if(c == ']'){
                sqr--;
            }
            if(c == ')'){
                par--;
            }
            if(c=='}'){
                curl--;
            }
        }
        System.out.println(sqr);
        System.out.println(par);
        System.out.println(curl);
        if(sqr == 0 && par == 0 && curl == 0){
            System.out.println("Valid");
        }
        else{
            System.out.println("No");
        }
    }
}
