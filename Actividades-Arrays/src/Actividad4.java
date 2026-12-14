import java.util.Scanner;
public class Actividad4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numArray = new int[10];
        System.out.println("Introduce 10 numeros");
        for (int i=0;i<10;i++) {
            numArray[i]=scanner.nextInt();
        }
        for (int i : numArray) {
            if(i%2==1) {
                System.out.println(i);
            }
        }
    }
}
