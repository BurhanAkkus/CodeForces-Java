import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

import static java.util.Collections.swap;

public class _2084C implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");
    static final int MAX = 200000;
    int[] a = new int[MAX + 5];
    int[] b = new int[MAX + 5];
    int[] bPrime = new int[MAX + 5];
    int[] pairs = new int[MAX + 5];
    boolean[] placed = new boolean[MAX + 5];
    int[][] moves = new int[MAX + 5][2];

    public static void main(String[] args) {
        new Thread(null, new _2084C(), "", 256 * (1L << 20)).start();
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

    private void swapElements(int i,int j){
        int tempA =a[i];
        a[i] = a[j];
        a[j] = tempA;
        int tempB =b[i];
        b[i] = b[j];
        b[j] = tempB;
        if(pairs[i] != i && pairs[j] != j) {
            pairs[pairs[i]] = j;
            pairs[pairs[j]] = i;
            int tempPair = pairs[i];
            pairs[i] = pairs[j];
            pairs[j] = tempPair;
        }
        else if(pairs[i] == i){
            pairs[i] = pairs[j];
            pairs[j] = j;
            pairs[pairs[i]] = i;
        }
        else{
            pairs[j] = pairs[i];
            pairs[i] = i;
            pairs[pairs[j]] = j;
        }
    }

    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            int n = readInt();
            for(int i = 0; i < n; i++){
                a[i] = readInt();
                placed[i] = false;
            }
            for(int i = 0; i < n; i++){
                b[i] = readInt();
                bPrime[b[i]] = i;
            }
            int i = 0;
            boolean selfEqual = false;
            // check pairs
            for( ;i < n; i++){
                int j = bPrime[a[i]];
                if(a[j] == b[i] && !(selfEqual && i == j)){
                    pairs[i] = j;
                    pairs[j] = i;
                    if(i == j){
                        selfEqual = true;
                    }
                }
                else{
                    break;
                }
            }
            //Success
            if(i == n){
                int m = 0;
                for(int j = 0; j < n; j++){
                    if(pairs[j] == j && n % 2 == 1 && j != n/2){
                        moves[m][0] = Math.min(pairs[j],n/2) + 1;
                        moves[m++][1] = Math.max(pairs[j],n/2) + 1;
                        swapElements(j,n/2);
                    }
                        else if(pairs[j] != n - j - 1){
                            moves[m][0] = Math.min(pairs[j],n - j - 1) + 1;
                            moves[m++][1] = Math.max(pairs[j],n - j - 1) + 1;
                            swapElements(pairs[j], n - j - 1);
                        }

                }
                out.println(m);
                for(int j = 0 ; j < m; j++){
                    out.println(moves[j][0] + " " + moves[j][1]);
                }
            }
            else{
                out.println(-1);
            }
        }
    }

}