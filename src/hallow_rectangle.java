import java.net.SocketOption;
import java.util.Scanner;

public class hallow_rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totRows =  sc.nextInt();
        int totCols = sc.nextInt();

        //outerloop
        for(int i = 1; i <= totRows; i++) {
            //inner loop -columns
            for(int j = 1; j <= totCols; j++) {

                //cell -{i,j}
                if(i==1 || i==totRows || j==1 || j==totCols) {
                    System.out.print("*");
                }

                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
