import java.util.Scanner;
public class Actividad2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numArray = {1,2,3,4,5,67};
        System.out.println("Introduce un numero");
        int num = scanner.nextInt();
        for(int i : numArray) {
            if (i==num) {
                System.out.println(num + " es parte del Array de numeros");
                return;
            }
        }
        System.out.println(num + " no es parte del Array de numeros");
    }
}
