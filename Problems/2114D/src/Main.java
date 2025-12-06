import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");
    static final int MAX_N = 200005;
    int[] x = new int[MAX_N + 5];
    int[] y = new int[MAX_N + 5];
    int[] xToSort = new int[MAX_N + 5];
    int[] yToSort = new int[MAX_N + 5];
    int[] benHaricMaxX = new int[MAX_N + 5];
    int[] benHaricMinX = new int[MAX_N + 5];
    int[] benHaricMaxY = new int[MAX_N + 5];
    int[] benHaricMinY = new int[MAX_N + 5];


    public static void main(String[] args) {
        new Thread(null, new Main(), "", 256 * (1L << 20)).start();
    }

    public void run() {
        try {
            long t1 = System.currentTimeMillis();
            if (System.getProperty("ONLINE_JUDGE") != null) {
                in = new BufferedReader(new InputStreamReader(System.in));
                out = new PrintWriter(System.out);
            } else {
                in = new BufferedReader(new InputStreamReader(System.in));
                out = new PrintWriter(System.out);
            }
            Locale.setDefault(Locale.US);
            solve();
            in.close();
            out.close();
            long t2 = System.currentTimeMillis();
            System.err.println("Time = " + (t2 - t1));
        } catch (Throwable t) {
            t.printStackTrace(System.err);
            System.exit(-1);
        }
    }


    //Util Functions
    String readString() throws IOException {
        while (!tok.hasMoreTokens()) {
            tok = new StringTokenizer(in.readLine());
        }
        return tok.nextToken();
    }

    int readInt() throws IOException {
        return Integer.parseInt(readString());
    }

    long readLong() throws IOException {
        return Long.parseLong(readString());
    }

    double readDouble() throws IOException {
        return Double.parseDouble(readString());
    }


    ArrayList<Integer> readIntArrayList(int length) throws IOException {
        ArrayList array = new ArrayList();
        for(int input = 0; input < length; input++){
            array.add(readInt());
        }
        return array;
    }

    int[] readIntList(int length) throws IOException {
        int[] array = new int[length];
        for(int input = 0; input < length; input++){
            array[input] = readInt();
        }
        return array;
    }

    void readIntList(int[] array,int length) throws IOException {
        for(int input = 0; input < length; input++){
            array[input] = readInt();
        }
    }

    // Helper functions

    int[] bitsRep(int n){
        int[] bits = new int[22];
        int i = 0;
        while(n > 0){
            bits[i++] = n % 2;
            n = n / 2;
        }
        return bits;
    }

    boolean[] bitsBool(int[] intArray){
        boolean[] bits = new boolean[intArray.length];
        for(int i = 0; i < intArray.length; i++)
            bits[i] = intArray[i] > 0;

        return bits;
    }

    int[] arrayTopla(int[] a, int[] b){
        int[] sum = new int[Math.max(a.length,b.length)];
        for(int i = 0; i < sum.length; i++){
            if(i < a.length){
                sum[i] += a[i];
            }
            if(i < b.length){
                sum[i] += b[i];
            }
        }
        return sum;
    }
    void arrayTopla(long[] a, long[] b){
        for(int i = 0; i < Math.min(a.length,b.length); i++){
            a[i] += b[i];
        }
    }

    int[] arrayCikar(int[] a, int[] b){
        int[] fark = new int[Math.max(a.length,b.length)];
        for(int i = 0; i < fark.length; i++){
            if(i < a.length){
                fark[i] += a[i];
            }
            if(i < b.length){
                fark[i] -= b[i];
            }
        }
        return fark;
    }
    // Helper Class

    int binarySearch(List<Integer> list, int eleman) {
        int l = 0;
        int r = list.size();
        while (r - l > 1) {
            int m = (l + r) / 2;
            if (list.get(m) > eleman) {
                r = m;
            } else {
                l = m;
            }
        }
        return l;
    }

    int binarySearch(int[] list, int eleman, int len) {
        int l = 0;
        int r = len;
        while (r - l > 1) {
            int m = (l + r) / 2;
            if (list[m] > eleman) {
                r = m;
            } else {
                l = m;
            }
        }
        return l;
    }

    long calculateAns(int i, int monsterNumber){
        long kalanMaxX = benHaricMaxX[i];
        long kalanMinX = benHaricMinX[i];
        long kalanMaxY = benHaricMaxY[i];
        long kalanMinY = benHaricMinY[i];
        long restArea = (kalanMaxX - kalanMinX  + 1) * (kalanMaxY - kalanMinY + 1);
        if(restArea > monsterNumber - 1){
            return restArea;
        }
        else{
            long maxKenar = Math.max((kalanMaxX - kalanMinX) , (kalanMaxY - kalanMinY)) + 1;
            long minKenar = Math.min((kalanMaxX - kalanMinX) , (kalanMaxY - kalanMinY)) + 1;
            return (maxKenar + 1) * minKenar;
        }
    }


    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            int n = readInt();
            for(int i = 0; i < n; i++){
                x[i] = readInt();
                xToSort[i] = x[i];
                y[i] = readInt();
                yToSort[i] = y[i];
            }
            if(n == 1){
                out.println(1);
                continue;
            }
            Arrays.sort(xToSort,0,n);
            Arrays.sort(yToSort,0,n);
            for(int i = 0; i < n; i++){
                benHaricMinX[i] = xToSort[0] == x[i] ? xToSort[1] : xToSort[0];
                benHaricMaxX[i] = xToSort[n - 1] == x[i] ? xToSort[n - 2] : xToSort[n - 1 ];
                benHaricMinY[i] = yToSort[0] == y[i] ? yToSort[1] : yToSort[0];
                benHaricMaxY[i] = yToSort[n - 1] == y[i] ? yToSort[n - 2] : yToSort[n - 1];
            }
            long ans = Long.MAX_VALUE;
            for(int i = 0; i < n; i++){
                ans = Math.min(ans,calculateAns(i,n));
            }
            out.println(ans);

        }
    }

}