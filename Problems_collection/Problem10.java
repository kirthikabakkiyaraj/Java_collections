//Problem 10. Sort names alphabetically

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class Problem10 {
   public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    sc.nextLine();
    String []arr = new String[n];
    for(int i=0;i<n;i++){
        arr[i] = sc.nextLine();
    }
    ArrayList<String> list = new ArrayList<>();
    for(String str : arr){
        list.add(str);
    }
    Collections.sort(list);
    // for(String str : arr){
    //     Collection.sort(list);
    // }
    System.out.println(list);
   } 
}
