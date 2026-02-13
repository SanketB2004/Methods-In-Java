import java.util.Scanner;

public class passingArgument__03 {
    public static void greet(String name) {
        System.out.println("Hi " + name);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        greet(sc.nextLine());

        sum(5, 5, 5);
    }

    public static void sum(int a, int b, int c) {

        System.out.println(a + b + c);
    }
}
