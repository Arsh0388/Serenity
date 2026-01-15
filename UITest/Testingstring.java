package Wesco.UITest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class  Testingstring{
    public static void main(String args[]) {
        String s = "Sachin";
        s = s.concat(" Tendulkar");
        System.out.println(s);

        int[] arr = new int[]{1, 2, 3, 4, 2, 7, 9, 9, 3, 9};

//        HashMap<Integer, Integer> tracker = new HashMap<>();
//        for (int i = 0; i < arr.length; i++) {
//            if (tracker.containsKey(arr[i])) {
//                int count = tracker.get(arr[i]) + 1;
//                tracker.put(arr[i], count);
//                System.out.println(arr[i]);
//
//            } else tracker.put(arr[i], 1);
//
//
//        }

        // printing keys using values
//        X -> 1
//        Y -> 2
//        Z -> 3
        HashMap<Character,Integer> tracker = new HashMap<>();
        tracker.put('X',1);
        tracker.put('Y',2);
        tracker.put('Z',3);

        List<Integer> list;
        for (Map.Entry<Character,Integer> obj : tracker.entrySet()) {

            // iterate over objects
            System.out.println(obj.getKey());
        }


    }
}