import java.util.Scanner;

public class patterns_using_loop {
    public static void Floyds_triangle(int n){

        for(int i=1;i<=n;i++){

            int counter = 1;
            for (int j=1;j<=i;j++){
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }

    public static void triangle(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if( (i+j) % 2 ==0 ){
                    System.out.print("1");
                }
                else {
                    System.out.print("0");
                }
            }

            System.out.println();
        }
    }

    public static void butterflypattern(int n){

        //1st half

        for(int i=1;i<=n;i++){
            //start i
            for(int j=1;j<=i;j++){
                System.out.print("@");
            }

            // spaces = 2*(n-i)
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }

            //starts i
            for(int j=1;j<=i;j++){
                System.out.print("@");
            }

            System.out.println();
        }

        //2nd half

        for(int i=n;i>=1;i--){
            //start i
            for(int j=1;j<=i;j++){
                System.out.print("@");
            }

            // spaces = 2*(n-i)
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }

            //starts i
            for(int j=1;j<=i;j++){
                System.out.print("@");
            }

            System.out.println();
        }
    }

    public static void solid_rhombus(int n){
        for (int i = 1; i <= n; i++) {
            //spaces
            for (int j = 1; j <= (n-i); j++) {
                System.out.print(" ");
            }

            //stars

            for(int j = 1; j <= n; j++) {
                System.out.print("#");
            }

            System.out.println();
        }
    }

    public static void hallow_rhombus(int n){
        for (int i = 1; i <= n; i++) {
            //spaces
            for (int j = 1; j <= (n-i); j++) {
                System.out.print(" ");
            }

            //hollow rectangle -stars
            for(int j = 1; j <= n; j++) {
                if(i ==1 || i ==n || j ==1 || j ==n){
                    System.out.print("#");
                }
                else{
                    System.out.print(" ");
                }
            }

            System.out.println();

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
//        Floyds_triangle(n);
//        triangle(n);
//        butterflypattern(n);

//        solid_rhombus(n);

        hallow_rhombus(n);
    }
}
