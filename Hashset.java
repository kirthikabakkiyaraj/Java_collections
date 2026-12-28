import java.util.*;
class Hashset{
    public static void main(String [] args){
        HashSet<Integer> set = new HashSet<>();
        //10, 30, 40, 20, 50, 80, 30
        set.add(10);
        set.add(30);
        set.add(40);
        set.add(20);
        set.add(50);
        set.add(80);
        set.add(30);
        set.add(100);

        TreeSet<Integer> treeSet = new TreeSet<>(set);
        System.out.println(treeSet);
    }
}