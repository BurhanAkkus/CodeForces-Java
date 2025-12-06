import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    static final int MAX = 200000;
    long[] numbers = new long[MAX+3];
    long[] prefixSums = new long[MAX+3];
    long[] previousMinPrefixSum = new long[MAX+3];
    long[] b = new long[MAX+3];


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

    static long min(long... vals) {
        long res = Long.MAX_VALUE;
        for (long v : vals) res = Math.min(res, v);
        return res;
    }

    static long max(long... vals) {
        long res = Long.MIN_VALUE;
        for (long v : vals) res = Math.max(res, v);
        return res;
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
            if (list[m] > eleman * 4) {
                r = m;
            } else {
                l = m;
            }
        }
        if(list[l] > eleman * 4){
            return l - 1;
        }
        return l;
    }

    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            long n =readLong();
            boolean AlicePlays = readInt() %2 == 1;
            for(int i = 0; i < n; i++){
                numbers[i] = readLong();
            }
            for(int i = 0; i < n; i++){
                b[i] = readLong();
            }
            prefixSums[0] = numbers[0];
            for(int i = 1; i < n; i++){
                prefixSums[i] = prefixSums[i - 1] + numbers[i];
            }

            int previousMin = -1;
            long maxAns = Long.MIN_VALUE;
            if(AlicePlays){
                previousMinPrefixSum[0] = 0;
                for(int i = 1; i < n ; i++) {
                    previousMinPrefixSum[i] = Math.min(previousMinPrefixSum[i - 1],prefixSums[i - 1]);
                }
                long bendenSonrakiMaxPrefixSum = prefixSums[Math.toIntExact(n - 1)];
                int bendenSonrakiMaxPrefixSumIndex = Math.toIntExact(n - 1);
                for(int i = Math.toIntExact(n - 1); i >= 0; i--){
                    if(prefixSums[i] > bendenSonrakiMaxPrefixSum){
                        bendenSonrakiMaxPrefixSumIndex = i;
                    }
                    bendenSonrakiMaxPrefixSum = Math.max(bendenSonrakiMaxPrefixSum,prefixSums[i]);
                    long newPreviousMin = Math.min(previousMinPrefixSum[i],prefixSums[i] + b[i]);
                    if(bendenSonrakiMaxPrefixSumIndex == i){
                        newPreviousMin = previousMinPrefixSum[i];
                    }
                    maxAns = Math.max(maxAns,bendenSonrakiMaxPrefixSum + b[i] - newPreviousMin );
                }
            }
            else{
                long previousMinLong = 0L;
                for(int i = 0; i < n; i++){
                    maxAns = Math.max(maxAns,prefixSums[i] - previousMinLong);
                    previousMinLong = Math.min(previousMinLong,prefixSums[i]);
                }
            }
            out.println(maxAns);


        }
    }

}