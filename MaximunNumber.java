
package Assignment7;
    import java.util.Scanner;
public class MaximunNumber {
        public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = A.nextInt();
        int[] Mang = new int[n];
        for (int i =0; i<n; i++){
            System.out.print("enter " + (i+1) + ": ");
            Mang[i] = A.nextInt();
        }
        int max = Mang[0];
        int min = Mang[0];
        for (int i =1; i<n; i++){
        if (Mang[i] > max){
        max = Mang[i];
        }
            } 
         for (int i =1; i<n; i++){
         if (Mang[i]< min){
        min = Mang[i];
        }
        }  
            System.out.println("Max: "+max);
            System.out.println("Min: "+min);
    }
}
