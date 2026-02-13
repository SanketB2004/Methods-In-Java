import java.util.Scanner;
// power problem ex 2resto power 5 = 32 
public class libraryFun {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         double a = sc.nextDouble();
         double b = sc.nextDouble();
         double c = sc.nextDouble();
         double d = sc.nextDouble();
         


        // int pow = 1 ; 
        // for (int i = 1; i <= b; i++) {

        // pow *= a;

        // }

        // System.out.println(pow);

        // or  
        // this is a build in function of library 

        //System.out.println(Math.pow(a,b));

        // next
        //System.out.println(Math.sqrt(a));
// System.out.println(Math.cbrt(3.1415));

// sout
// System.out.println(Math.floor(3.14));

// System.out.println(Math.max(4, 8));
// System.out.println(Math.min(4, 8));

// System.out.println((Math.max(a, Math.max(b ,c) )));

// list in 4 no userinput 

System.out.println(Math.min(Math.min(a, b), Math.min(d, c)));

    }

}

