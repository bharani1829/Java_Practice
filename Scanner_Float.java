import java.util.Scanner;
class Floataddition{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Float Number: ");
        float d = sc.nextFloat();

        System.out.println("Enter Second Float Number: ");
        float e = sc.nextFloat();

        float f = d+e;
        System.out.println("Float Sum : " + f);
  

    }
}