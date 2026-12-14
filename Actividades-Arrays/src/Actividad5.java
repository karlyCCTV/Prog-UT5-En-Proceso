public class Actividad5 {
    public static void main(String[] args) {
        int[] numArray = {2, 1, 6, 2, 3, 3, 4};
        System.out.println(condicionalMax(numArray));
        System.out.println(mathMax(numArray));
    }
    public static int condicionalMax(int[] a) {
        int max = 0;
        for (int i=0;i < a.length -1 ; i++) {
            if (a[i] > a[i+1]) {
                if (max < a[i]) {
                    max = a[i];
                }
            } else {
                if (max < a[i+1]) {
                    max = a[i];
                }
            }
        }
        return max;
    }

    public static int mathMax(int[] a) {
        int max = a[0];
        for (int i=1; i < a.length ; i++) {
            max = Math.max(max, a[i]);
        }
        return max;
    }
}
