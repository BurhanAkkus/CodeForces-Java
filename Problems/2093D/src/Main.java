package src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");
    static final int MAX = 100000;
    int[] numbers = new int[MAX + 5];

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
        if(list.size() <= l){
            return -1;
        }
        if(list.get(l) <= eleman){
            if(list.size() == l + 1)
                return -1;
            else{
                return l + 1;
            }
        }
        return l;
    }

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

    int askOriginalPermutation(int l, int r) throws IOException {
        out.println("1 " + l + " " + r);
        out.flush();
        return readInt();
    }
    int askModifiedPermutation(int l, int r) throws IOException {
        out.println("2 " + l + " " + r);
        out.flush();
        return readInt();
    }

    int findL(int n,int c) throws IOException {
        int lowerBound = 1;
        int upperBound = n;
        while(lowerBound < upperBound){
            int mid = (lowerBound + upperBound) /2;
            int diff = askModifiedPermutation(1,mid) - askOriginalPermutation(1,mid) ;
            if(diff == 0){
                lowerBound = mid + 1;
            }
            else{
                if(diff < c){
                    return mid - diff + 1;
                }
                else{
                    upperBound = mid;
                }
            }
        }
        return lowerBound;
    }

    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            int n = readInt();
            int q = readInt();
            for(int query = 0; query < q; query++) {
                String line = readString();
                if (line.charAt(1) == '>') {
                    long x = readLong();
                    long y = readLong();
                    out.println(solveQuery1(x, y,n));
                } else {
                    long d = readLong();
                    long[] xy = solveQuery2(d,n);
                    out.println(xy[0] + " " + xy[1]);
                }
            }
        }
    }

    private long[] solveQuery2(long d,int n) {
        long[] xy = new long[2];
        long thresh = (long) Math.pow(2,2*n-2);
        if(n == 0){
            return new long[]{1,1};
        }
        if(d <= thresh)
        {
            return solveQuery2(d,n-1);
        }
        else if(d <= 2 * thresh){
            long[] rest = solveQuery2(d- thresh,n-1);
            xy[0] = (long) (Math.pow(2,n - 1) + rest[0]);
            xy[1] = (long) (Math.pow(2,n -1) + rest[1]);
        }
        else if(d <= 3 * thresh){
            long[] rest = solveQuery2(d- 2 * thresh,n-1);
            xy[0] =(long) Math.pow(2,n - 1) + rest[0];
            xy[1] = rest[1];
        }
        else{
            long[] rest = solveQuery2(d- 3 * thresh,n-1);
            xy[0] = rest[0];
            xy[1] = (long) Math.pow(2,n - 1) + rest[1];
        }
        return xy;
    }

    private long solveQuery1(long x, long y, int n) {
        if(n == 0){
            return 1;
        }
        long thresh = (long) Math.pow(2,2*n-2);
        long edgeThresh = (long) Math.pow(2,n - 1);
        if(x <= edgeThresh && y <= edgeThresh){
            return solveQuery1(x,y,n-1);
        }
        else if(x <= edgeThresh){
            return  (3 * thresh + solveQuery1(x,y - edgeThresh,n-1));
        }
        else if( y <= edgeThresh){
            return (2*thresh + solveQuery1(x - edgeThresh,y,n-1));
        }
        else{
            return thresh + solveQuery1(x - edgeThresh,y - edgeThresh,n-1);
        }

    }

}