import java.util.Scanner;
class Intaddition{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First integer Number: ");
        int a = sc.nextInt();

        System.out.println("Enter Second ineteger Number: ");
        int b = sc.nextInt();

        int c = a+b;
        System.out.println("Integer Sum : " + c);
        sc.close();


    }
}