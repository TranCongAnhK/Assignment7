
package Assignment7;
    import java.util.Scanner;
public class SearchX {
    public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        System.out.print("Enter X: ");
        int x = A.nextInt();
        
        int[] Array = {2,5,6,7,5,10,11,11,15,16,5,10};
        
        int count=0;
        for (int num : Array ){
        if (num == x){
        count++;
        }
        }
        System.out.println("The number "+x+ " appears "+count+" times.");
    }
}
