import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    int MAX = 100 * 100 * 10 * 2;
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

    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++) {
            int n = readInt();
            readIntList(numbers,n);
            int evenIndexOne = -1;
            int evenIndexTwo = -1;
            for(int i = 0; i < n; i++){
                if(numbers[i] % 2 == 0){
                    if(evenIndexOne == -1){
                        evenIndexOne = i;
                    }
                    else {
                        evenIndexTwo = i;
                        break;
                    }
                }
            }
            if(evenIndexTwo != -1){
                out.println(numbers[evenIndexOne] + " " + numbers[evenIndexTwo]);
                continue;
            }
            boolean ciftModTekCift = false;
            for(int i = 0; i < evenIndexOne; i++){
                if( numbers[evenIndexOne] % numbers[i] == 0){
                    out.println(numbers[i] + " " + numbers[evenIndexOne]);
                    ciftModTekCift = true;
                    break;
                }
            }
            if(ciftModTekCift){
                continue;
            }
            boolean solved = false;
            for(int i = 0; i < n - 1 && !solved; i++){
                if(numbers[i] %2 == 1 && numbers[i+1] %2 == 1){
                    if(numbers[i+1] < numbers[i] *2){
                        out.println(numbers[i] + " " + numbers[i+1]);
                        solved = true;
                    }
                }
            }
            if(!solved){
                for(int i = 0; i < n && !solved; i++){
                    for(int j = 0; j < i && !solved; j++){
                        if( (numbers[i] % numbers[j]) %2 == 0){
                            out.println(numbers[j] +" " + numbers[i]);
                            solved= true;
                        }
                    }
                }
            }
            if(!solved){
                out.println(-1);
            }


        }
    }

}