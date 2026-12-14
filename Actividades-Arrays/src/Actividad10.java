public class Actividad10 {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6};
        int aux = a[0];
        int i=a.length-1;
        a[0]= a[i];
        for (i--;i > 1; i--) {
            a[i+1] = a[i];
        }
        a[1] = aux;
        System.out.print("[");
        for (int p=0;p<a.length;p++) {
            if (p==a.length-1) {
                System.out.print(a[p] + "]");
        } else {
                System.out.print(a[p] + ", ");
            }   
        }
    }
}
