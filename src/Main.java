import java.sql.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//       int [] numbers = {20,10,40,30,50};
//       for (int i=0;i<numbers.length;i++){
//           Arrays.sort(numbers) ;
//           System.out.println(numbers[i]);
//       }

//        System.out.println(Arrays.toString(numbers));
        Scanner SC = new Scanner(System.in);
//        int x,y,z;
//        System.out.println("Enter the max number: ");
//        x=SC.nextInt();
//        y=SC.nextInt();
//        z=SC.nextInt();
//        int max=x;
//        if (y>max){
//            max=y;
//        }
//        if (z>max){
//            max  =z;
//        }
//        double average=(z+y+x)/3.0;
//        System.out.println("the maxx"+max);
//        System.out.println("the avrsge: "+average);

        //-------------------------------------------------------------
//        System.out.print("enter the row: ");
//        int row = SC.nextInt();
//
//
//        for (int i=1;i<=row;i++){
//            for (int s=1;s<=row-i;s++){
//                System.out.print(" ");
//            }
//             for (int j=1;j<=2*i-1;j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        for (int i=row-1;i>=1;i--){
//            for (int s=1;s<=row-i;s++){
//                System.out.print(" ");
//            }
//            for (int j=1;j<=2*i-1;j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
        System.out.print("enter: ");
        int n=SC.nextInt();

        double[] p = new double[n];
        double sum = 0.0;


        for (int i = 0; i < p.length; i++) {
            System.out.print("Price " + (i + 1) + ":");
            p[i] = SC.nextDouble();
            sum += p[i];
        }
        System.out.println();


        double biggest=p[0];
        double smallest=p[0];
        for (int i = 0; i < p.length; i++) {
            System.out.println("Item " + (i + 1) + ":"+p[i]);
            if (p[i]> biggest){
                biggest = p[i];
            }

            if (p[i] < smallest){
                smallest = p[i];
            }

        }
        System.out.println();
        double average = sum/p.length;
        double d_v=0;
        System.out.print("more: ");
        for (int i = 0; i < p.length; i++) {
            if (p[i]>average){
                System.out.print( (int) p[i] + " ");
                d_v++;
            }
        }
        System.out.println();
        System.out.println("total: "+sum);
        System.out.println("biggest: "+biggest);
        System.out.println("smallest: "+smallest);
        System.out.println("average: "+average);
        System.out.println("c: "+d_v);

    }
}

