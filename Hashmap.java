//1. Count Frequency of Each Element

// import java.util.*;
// class Hashmap{
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int []arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int ele : arr){
//             map.put(ele,map.getOrDefault(ele,0)+1);
//         }
//         System.out.println(map);
//     }
// }


//2. Find the Most Frequent Element
// import java.util.*;
// class Hashmap{
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int []arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int max = 0;
//         int key = 0;
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int ele : arr){
//             map.put(ele,map.getOrDefault(ele,0)+1);
//             if(max<map.get(ele)){
//                 max = map.get(ele);
//                 key = ele;
//             }
//         }
//         System.out.println("OutPut" +key);
        
//     }
// }

//3. Find the First Non-Repeating Element
// import java.util.*;
// class Hashmap{
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int []arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int min = Integer.MAX_VALUE;
//         int key = 0;
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int ele : arr){
//             map.put(ele,map.getOrDefault(ele,0)+1);
//             if(min>map.get(ele)){
//                 min = map.get(ele);
//                 key = ele;
//             }
//         }
//         System.out.println("OutPut" +key);
        
//     }
// }

//4. Count Character Frequency

// import java.util.*;
// class Main{
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         HashMap<Character,Integer> map = new HashMap<>();
//         for(int i=0;i<str.length();i++){
//             char ch = str.charAt(i);
//             map.put(ch,map.getOrDefault(ch,0)+1);
//         }
//         System.out.println(map);
//     }
// }


//5.Print Un-dulicate element
// import java.util.*;
// class Main{
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int []arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         HashMap<Integer,Integer> map = new HashMap<>();
//         ArrayList<Integer> list = new ArrayList<>();
//         for(int ele : arr){
//             map.put(ele,map.getOrDefault(ele,0)+1);
//         }
//         for(int ele : arr){
//             if(map.get(ele) == 1){
//                 list.add(ele);
//             }
//         }
//         System.out.println(list);
//     }
// }

//6.Check Whether Two Arrays Have the Same Frequency

import java.util.*;
class Main{
    public static void main(String [] args){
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
        HashMap<Integer,Integer> map1 = new HashMap<>();
        HashMap<Integer,Integer> map2 = new HashMap<>();


        for(int ele : arr1){
            map1.put(ele,map1.getOrDefault(ele,0)+1);
        }

        for(int ele : arr2){
            map2.put(ele,map2.getOrDefault(ele,0)+1);
        }

        if(map1.equals(map2)){
            System.out.println("Same");
        }
        else{
            System.out.println("Different");
        }
    }
}