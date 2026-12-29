import java.util.Scanner;
class ScannerString{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First String : ");
        String h = sc.next();

        System.out.println("Enter second string : ");
        String i = sc.next();

        String j = h + i;

        System.out.println("String :" + j);
        sc.close();


    }
}