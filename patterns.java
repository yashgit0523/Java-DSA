import java.util.*;

public class patterns {
    public static void main(String[] args) {
        // for(int line=0 ; line<=4; line++) {
        //     for(int star=0; star<=line ; star++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // int n = 5;
        // for(int line=1; line<=5; line++) {
        //     for(int star=1; star<=n-line+1; star++) {
        //         System.out.print("*");
        //     }
        // System.out.println();
        // }




        // int n = 4;
        // int num = 1;
        // for(int line=1; line<=n; line++) {
        //     for(int chars=1; chars<=line; chars++) {
        //         System.out.print(num + " ");
        //         num++;
        //     }
        // System.out.println();
        // }



        // int n = 4;
        // for(int i=0; i<=4; i++) {
        //     //space
        //     for(int j=0; j<4-i-1; j++) {
        //         System.out.print(" ");
        //     }
        //     //star
        //     for(int j=0; j<2*i+1; j++) {
        //          System.out.print("*");
        //     }
        //     //space
        //     for(int j=0; j<4-i-1; j++) {
        //         System.out.print(" ");
        //     }
        // System.out.println();
        // }



        int n = 5;
        for(int i=0; i<=5; i++) {
            //space
            for(int j=0; j<i; j++) {
                System.out.print(" ");
            }
            //star
            for(int j=0; j<2*n-(2*i+1); j++) {
                 System.out.print("*");
            }
            //space
            for(int j=0; j<i; j++) {
                System.out.print(" ");
            }
        System.out.println();
        }
    }
}