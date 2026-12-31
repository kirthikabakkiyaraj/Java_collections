//Sort students by marks Task: Each student has a name and mark. 
// Sort by marks descending; for equal marks, sort names ascending. 
// Constraints: 1 ≤ N ≤ 10^4; 0 ≤ marks ≤ 100; unique student names. 
// Input: N lines: name mark 
// Output: Sorted student records, one per line 
// Sample input 4 Mia 80 Arun 92 Zara 80 Dev 92 
// Sample output Arun 92 Dev 92 Mia 80 Zara 80

//import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class Problem13 {
   public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    TreeMap<String,Integer> map = new TreeMap<>();
    for (int i = 0; i < n; i++) {
    String name = sc.next();
    int mark = sc.nextInt();
    map.put(name,mark);
    }
    System.out.println(map);


   } 
}
