package Array_ArrayList;

import java.util.ArrayList;

public class main {
    public static void main (String [] args){

        // Q. STORE 5 ROLL NUMBERS 

        int[] roll_numbers = new int[5];
        // OR
        int [] Roll_no = {12,42,23,4,29};

        // VERY IMPORTANT 

        // Array elements stores in heap memory.
        // Heaps Objects are not continuous 
        // The definition of array says the continuous data management but IN JAVA it may be Continuous (DEPENDS ON JVM)
        
        // JAVA mai Classes, String, int ,Hashmaps etc ye sb Heap memory mai save hote hai !

        // Primitive = byte, int, long, short, float , double, char, boolean 
        // Stack mai primitive data Type ki values store hoti hai 
        
        // Non Primitive = String , arrays, class, Objects, Interfaces (heap memory)

        // ArrayList 

        ArrayList<Integer> list = new ArrayList<> (10);
        list.add (10);
        list.add (23);
        list.add (1231);
        list.add (132);
        list.add (24);
        list.add (142);

        System.out.println(list);

        //  check JAVA Folder in OOP ARRAYLIST
        
    }
}
