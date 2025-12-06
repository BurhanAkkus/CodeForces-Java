import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    int[] numbers = new int[200005];
    long[] costs = new long[200005];
    int[] product = new int[200005];
    static final int MAX = 200005;
    static int[] spf = new int[MAX + 1];
    static void buildSpf() {
        for (int i = 2; i <= MAX; i++) {
            if (spf[i] == 0) {
                spf[i] = i;
                if ((long) i * i <= MAX) {
                    for (int j = i * i; j <= MAX; j += i) {
                        if (spf[j] == 0) spf[j] = i;
                    }
                }
            }
        }
        // asal kalanlar için
        for (int i = 2; i <= MAX; i++) if (spf[i] == 0) spf[i] = i;
    }

    static int factorizeToArrays(int x, int[] primes, int[] counts) {
        int m = 0;
        while (x > 1) {
            int p = spf[x], c = 0;
            while (x % p == 0) { x /= p; c++; }
            primes[m] = p;
            counts[m] = c;
            m++;
        }
        return m;
    }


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

    public boolean gcd1(int[] product, int n) {
        boolean flag = false;
        int primeIndex = 0;
        int[] primes = new int[16];
        int[] counts = new int[16];
        int m = factorizeToArrays(n, primes, counts);
        for(int i = 0; i <m ;i++){
            if(product[primes[i]] > counts[i]){
                flag = true;
                break;
            }
        }
        return flag;
    }
    public boolean gcd2(int[] product, int n) {
        boolean flag = false;
        int primeIndex = 0;
        int[] primes = new int[16];
        int[] counts = new int[16];
        int m = factorizeToArrays(n, primes, counts);
        for(int i = 0; i <m ;i++){
            if(product[primes[i]] > 0){
                flag = true;
                break;
            }
        }
        return flag;
    }

    void primeFactorize(int n){
        int[] primes = new int[16];   // 200000 için en fazla ~8 farklı asal yeter, 16 güvenli
        int[] counts = new int[16];
        int m = factorizeToArrays(n, primes, counts);
        for(int i = 0; i < m; i++){
            product[primes[i]] += counts[i];
        }

    }

    void solve() throws IOException {
        int t = readInt();
        buildSpf();
        for (int problem = 0; problem < t; problem++){
                int n = readInt();
                for(int i = 0; i < 200005; i++){
                    product[i] = 0;
                }
                for(int i = 0; i < n; i++){
                    numbers[i] = readInt();
                    primeFactorize(numbers[i]);
                }
                 for(int i = 0; i <n; i++){
                    costs[i] = readLong();
                }
                // check if already satisfied
                long ans = 0;
                boolean solved = false;
                for(int i = 0; i < n; i++){
                    if(gcd1(product,numbers[i])){
                        solved = true;
                        break;
                    }
                }
                if(solved) {
                    out.println(0);
                    continue;
                }
                // check for 1 increment
                for(int i = 0; i < n; i++){
                    if(gcd2(product,numbers[i] + 1)){
                        solved = true;
                        ans = costs[i];
                        break;
                    }
                }
                if(solved){
                    out.println(ans);
                }
                else{
                    out.println(2);
                }
        }
    }

}