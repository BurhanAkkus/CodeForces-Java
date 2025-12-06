package src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

import static java.util.Collections.swap;

public class _2077A implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");
    static final int MAX = 400000;
    int[] numbers = new int[MAX+45];

    public static void main(String[] args) {
        new Thread(null, new _2077A(), "", 256 * (1L << 20)).start();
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
    int binarySearch(Long[] list, int eleman,int length) {
        int l = 0;
        int r = length;
        while (r - l > 1) {
            int m = (l + r) / 2;
            if (list[m] > eleman) {
                r = m;
            } else {
                l = m;
            }
        }
        if(list[l] <= eleman){
            return l + 1;
        }
        return l;
    }



    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            int n = readInt();
            readIntList(numbers,2*n);
            Arrays.sort(numbers,0,2*n);
            long k = 0L;
            for(int i = 0; i < 2*n; i++){
                if(i >= n){
                    k += numbers[i];
                }
                else{
                    k -= numbers[i];
                }
            }
            boolean kIsThere = false;
            for(int i = 0; i < 2*n; i++){
                if(numbers[i] == k){
                    kIsThere = true;
                    break;
                }
            }
            if (!kIsThere){
                out.print(k + " ");
                for(int i = 0; i < n ; i++){
                    out.print(numbers[2*n - 1 - i] + " " + numbers[i] + " ");
                }
                out.println();
            }
            else{
                if(k == numbers[2*n - 1]){
                    out.print(numbers[2*n - 1] + " ");
                    out.print(numbers[0] + " " + numbers[2*n - 2] + " ");
                    for(int i = 1; i < n - 1; i++){
                        out.print(numbers[2*n - 2 - i] + " " + numbers[i] + " ");
                    }
                    out.println((k + 2*numbers[2*n - 2] - 2*numbers[0]) + " " +numbers[n  - 1]);
                }
                else{
                    out.print(numbers[2*n - 1] + " ");
                    for(int i = 0; i < n - 1; i++){
                        out.print(numbers[2*n - 2 - i] + " " + numbers[i] + " ");
                    }
                    out.println((2L *numbers[2*n-1]  - k) + " " +numbers[n  - 1]);
                }
            }


        }
    }

}