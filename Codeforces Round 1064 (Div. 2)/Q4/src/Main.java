import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    static final int MAX = 500005;
    Long[] numbers = new Long[MAX + 5];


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

    int sendQuery(int currentBit,int i) throws IOException {
        out.println("? " + i + " " + (1<<(currentBit)));
        out.flush();
        return readInt();
    }

    long binaryToInt(int[] binaryArray){
        long answer = 0L;
        for(int i = 0; i < 30; i++){
            answer += (1<<i) * binaryArray[i];
        }
        return answer;
    }

    static long gcd(long a, long b){
        a = Math.abs(a); b = Math.abs(b);
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }


    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            long n = readLong();
            long q = readLong();
            for(int i = 0 ; i < n; i++){
                numbers[i] = readLong();
            }
            Arrays.sort(numbers,0,(int)n,Comparator.reverseOrder());
            PriorityQueue<Long> maxHeap = new PriorityQueue<>((a,b) -> Long.compare(b,a));
            for(int i = 0; i < Math.min(n,50); i++){
                maxHeap.add(numbers[i]);
            }
            for(int i = 0; i < q; i++){
                long c =  readLong();
                long ans = 0L;
                maxHeap.clear();
                for(int j = 0; j < Math.min(n,50); j++){
                    maxHeap.add(numbers[j]);
                }
                while(c > 0){
                    Long maxKullanilmamisA = maxHeap.poll();
                    int msbC = 63 - Long.numberOfLeadingZeros(c);
                    int msbHeap = 63 - Long.numberOfLeadingZeros(maxKullanilmamisA);
                    long msbCPow = (long) Math.pow(2,msbC);
                    if(msbHeap > msbC){
                        c = 0;
                    }
                    else if(msbHeap == msbC) {
                        maxKullanilmamisA -=  msbCPow;
                        c -= msbCPow;
                        maxHeap.add(maxKullanilmamisA);
                    }
                    else {
                        ans += (long) Math.pow(2,msbC) - maxKullanilmamisA;
                        maxKullanilmamisA = 0L;
                        maxHeap.add(maxKullanilmamisA);
                        c -= msbCPow;
                    }
                }
                out.println(ans);
            }
        }
    }
}