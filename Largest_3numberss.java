public class Largest_3numberss {
    public static void main(String args[])
    {
        int a = 10,b = 40, c=30;

    //     if(a>b){
    //         if(a>c){
    //             System.out.println("A is largest");
    //         }
    //     }
    //     else{
    //         if(b>c){
    //             System.out.println("B is largest");
    //         }
    //         else{
    //             System.out.println("C is largest");
    //         }
    //     }
    // }
        if (a > b && a > c) {
            System.out.println("A is largest");
        } else if (b > a && b > c) {
            System.out.println("B is largest");
        } else {
            System.out.println("C is largest");
        }
    }

    
}
