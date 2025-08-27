
package Assignment7;
import java.util.Scanner;
public class ReverseArray {
    public static void main(String[] args) {
     Scanner A = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = A.nextInt(); 
        int[] Array = new int[n];
        
        for (int i =0; i<n; i++){
            System.out.print("Enter number " + (i+1)+ ": ");
            Array[i]=A.nextInt();
        }
        for (int i =0; i<Array.length /2; i++ ){
            int temp = Array[i];
            Array[i] = Array[n-i-1];
            Array[n-i-1] = temp;
        }
        for (int i=0; i< Array.length; i++){
            System.out.print(Array[i]+ "");
        }
    }
}
