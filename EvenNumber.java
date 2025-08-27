
package Assignment7;
    import java.util.Scanner;
    import java.util.ArrayList;
public class EvenNumber {
    public static void main(String[] args) {
        Scanner A = new Scanner (System.in);
        System.out.print("Nhap n: ");
        int n = A.nextInt();
        int[] Mang = new int[n];
        ArrayList<Integer> ToDoList = new ArrayList<>();
        
        for (int i =0; i< n; i++){
            System.out.println("Nhap phan tu thu "+(i+1)+": ");
            Mang[i]= A.nextInt();
        }
        for (int x : Mang){
        if (x %2 ==0){
        ToDoList.add(x);
        }
        }
        System.out.println("So Chan la: ");
        for (int x : ToDoList){
            System.out.println(x+" ");
        }
    }
}
