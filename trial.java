

public class trial {
    public static void main(String[] args) {

        System.out.println("Enter the number: ");
       EvenOdd(3);
       MaxOfTwo(23,43);
       MinOfTwo(34,45);
       Numbertype(0);
    }
     public static void  EvenOdd(int n){
         System.out.println((n%2==0)? "even": "odd");

    }
    public static  void MaxOfTwo(int a,int b){
        System.out.println((a>b)?a:b);
    }
    public static void MinOfTwo(int a ,int b){
        System.out.println((a<b)? a:b);
    }

    public static void Numbertype(int n){
        System.out.println((n>0)? "positive":(n<0)? "negative":"zero");
    }


}
