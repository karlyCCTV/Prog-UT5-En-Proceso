import java.util.Scanner;
public class Actividad9 {
    public static void main(String[] args) {
        int[] a = {1,1,2,2,2,3,4,3,1,3,2};
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = scanner.nextInt();
        int count = 0;
        for (int i : a) {
            if(i == num) {
                count++;
            }
        }
        System.out.println(num + " aparece un total de " + count + " veces");
    }
}
