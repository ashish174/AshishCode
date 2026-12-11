package algo.practice.a_common_code_functions;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/**
 * This class contains various methods for manipulating arrays (such as sorting and searching).
 * This class also contains a static factory that allows arrays to be viewed as lists(fixed size).
 */
public class ArraysSample {
    // array [] uses length, String uses length(), Collection uses size()

    Integer[] arr = {1,2,3,4,5};
    Integer[][] arr2D = {{1,10}, {2, 20}, {3, 30}};

    void sample(){
        //also can use Comparator.reverseOrder()
        Arrays.sort(arr, Collections.reverseOrder());
        Arrays.sort(arr, ((o1,o2) -> o2-o1));


        //Arrays.fill : Fill all position with value 4
        Arrays.fill(arr, 4);

        //Arrays.sort(arr);
        //Arrays.sort(arr, comparator); //do inplace sort
        //Arrays.copyOf(arr)
        //Arrays.asList(1,2,3,4) // fixed size

        //Arrays.sort(T[] a, Comparator<? super T> c) sorts an array of T
        int[][] arr = new int[10][2];
        Arrays.sort(arr, Comparator.comparing(arrElem -> arrElem[1]));


    }

    void checkAnagram(){
        //Check Array equality
        //Anagram check: count will store char counts/frequency for 26 alphabets for 2 strings
        int[] count1 = new int[26];
        int[] count2 = new int[26];

        String s1 = "listen";
        String s2 = "silent";

        for (char c : s1.toCharArray()) {
            count1[c - 'a']++;
        }
        for (char c : s2.toCharArray()) {
            count2[c - 'a']++;
        }

        // Compares all 26 frequency buckets directly
        boolean isAnagram = Arrays.equals(count1, count2);
        System.out.println(isAnagram); // true
    }

    public static void main(String[] args){
        //Arrays.sort(arr);
    }



}
