import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    int[] sonGorulme = new int[200004];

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
            int m = readInt();
            if(m >= 7){
                generalSolution(m);
            }
            else{
                if(m == 2){
                    out.println(-1);
                }
                else if(m == 3){
                    out.println("1 3");
                    out.println("2 3");
                }
                else if(m == 4){
                    out.println("1 4");
                    out.println("1 3");
                    out.println("1 2");
                }
                else if(m == 5){
                    out.println("5 4");
                    out.println("5 3");
                    out.println("5 2");
                    out.println("1 4");
                }
                else if(m == 6){
                    out.println("1 6");
                    out.println("1 2");
                    out.println("1 3");
                    out.println("1 4");
                    out.println("2 5");
                }
            }
        }
    }

    private void generalSolution(int m) {
        out.println("1 2");
        out.println("1 "+ (m - 4));
        for(int i = 3; i<= m;i++){
            if(i == m -4){
                continue;
            }
            else{
                out.println("2 "+ i);
            }
        }
    }
}