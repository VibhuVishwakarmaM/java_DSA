import java.util.Scanner;

public class inverted_and_rotated_half_pyramid {

    public void inverted(int n){

        for(int i = 1; i <= n; i++){
            //spaces

            for(int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }

            //dollars
            for(int j = 1; j <= i; j++){
                System.out.print("$");
            }
            System.out.println();
        }



    }

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter number of rows: ");

        int n = sc.nextInt();

        inverted_and_rotated_half_pyramid obj = new inverted_and_rotated_half_pyramid();

        obj.inverted(n);

    }




}



