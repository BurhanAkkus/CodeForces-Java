import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    static final int MAX = 100005;
    long[] numbers = new long[MAX + 5];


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
            int n = readInt();
            int k = readInt();
            String originalLine = readString();
            String finalLine = readString();
            StringBuilder answer = new StringBuilder();
            boolean solvable = true;
            int lineCounter = 0;
            while(!originalLine.equals(finalLine) && solvable && k > 0){
                StringBuilder araStep = new StringBuilder(originalLine);
                int lastPointer = originalLine.length() - 1;
                int fazlaliksiz = originalLine.length() - 1;
                while(fazlaliksiz >= 0 && originalLine.charAt(fazlaliksiz) == finalLine.charAt(fazlaliksiz)){
                    fazlaliksiz--;
                }
                for(int i = fazlaliksiz; i > 0 && solvable; i--){
                        lastPointer = Math.min(lastPointer,i);
                        while(lastPointer >= 0 && originalLine.charAt(lastPointer) != finalLine.charAt(i)){
                            lastPointer--;
                        }
                        if(lastPointer < 0){
                            solvable = false;
                        }
                        else if(lastPointer != i){
                            araStep.setCharAt(lastPointer+1,originalLine.charAt(lastPointer));
                        }
                    }
                answer.append(araStep);
                answer.append('\n');
                lineCounter++;
                originalLine = araStep.toString();
                k--;
            }
            if(!solvable || !originalLine.equals(finalLine)){
                out.println(-1);
            }
            else{
                out.println(lineCounter);
                if(lineCounter > 0)
                out.println(answer.substring(0,answer.length() - 1));
            }

        }
    }
}