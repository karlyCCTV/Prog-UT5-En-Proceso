public class Actividad8 {
    public static void main(String[] args) {
        System.out.print("[");
        int[] a = {7, 4, 3, 2, 6, 1, 5, 8};
        int min = a[0];
        int aux = 0;
        int index = 0;
        for(int i= 0; i < a.length ; i++) {
            min = a[i];
            index = i;
            for(int l = i; l < a.length; l++) {
                if (a[l] < min) {
                    min = a[l];
                    index = l;
                }
            }
            aux=a[i];
            a[i]=min;
            a[index]=aux;
            if (i==a.length-1) {
                System.out.println(min + "]");
            } else {
            System.out.print(min + ", ");
            }
        }
    }
}