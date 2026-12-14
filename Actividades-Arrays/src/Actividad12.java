public class Actividad12 {
    public static void main(String[] args) {
        int[] a = {2, 3, 2, 5, 3, 5, 5, 7, 2, 3};
        int savedIter;
        int count =0;
        int[] saved = new int[a.length];
        int[] savedC = new int[a.length];
        for(int i = 0;i<a.length;i++) {
            if(!uniqueCheck(a[i],saved)) {
                continue;
            }
            saved[count]=a[i];
            savedIter=a[i];
            for(int l : a) {
                if (l==savedIter) {
                    savedC[count]++;
                }
            }
            System.out.println(saved[count] + " tiene " + savedC[count] + " apariciones");
            count++;
        }
    }
    public static boolean uniqueCheck(int check, int[] a) {
        for(int c: a)  {
            if (check==c) {
                return false;
            }
        }
        return true;
    }
}
