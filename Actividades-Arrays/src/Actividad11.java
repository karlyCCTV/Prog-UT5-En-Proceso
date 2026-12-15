public class Actividad11 {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        int[] b = {2,4,6,8,10};
        int[] result = new int[a.length];
        int count = 0;
        System.out.println("Los caracteres en los dos arrays son:");
        for(int i : a) {
            for (int l : b) {
                if (i==l) {
                    result[count] = i;
                    count++;
                }
            }
        }
        System.out.print("[");
        for (int p=0;p<result.length;p++) {
            if(result[p]==0) {
                continue;
            }
            if (result[p+1]==0) {
                System.out.print(result[p] + "]");
            } else {
                System.out.print(result[p] + ", ");
            }
        }
    }
}
