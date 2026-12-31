//Problem 8. Reverse a list

import java.util.ArrayList;
import java.util.Scanner;

public class Problem8 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int ele : arr){
            list.add(ele);
        }
        System.out.println(list.reversed());
    }
}
