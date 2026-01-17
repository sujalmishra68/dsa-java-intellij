import java.util.*;
public class alternateArray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println( "welcome to code Alternate of Array:");
        System.out.println("Enter the size element :");
        int n= sc.nextInt();
        int[] arr =  new int[n];
        System.out.println(" Enter "+n+" Element ");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
            alternate(arr);
    }

    public static void alternate(int[] arr){
        System.out.println("Alterate Element:");
        for (int i = 0; i < arr.length; i+=2) {
            System.out.println(arr[i]+" ");
        }

    }
}











//class Solution {
//    public static ArrayList<Integer> alternateElements(int[] arr) {
//
//        ArrayList<Integer> result = new ArrayList<>();
//
//        for (int i = 0; i < arr.length; i += 2) {
//            result.add(arr[i]);
//        }
//
//        return result;
//    }
//}

