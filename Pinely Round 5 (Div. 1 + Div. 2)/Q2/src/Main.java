import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    int MAX = 100;
    char[][] map = new char[MAX+2][MAX+2];
    int[] diagonalCountsArtan = new int[2*MAX + 5];
    int[] diagonalCountsAzalan = new int[2*MAX + 5];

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
            int blackCount = 0;
            Arrays.fill(diagonalCountsArtan, 0);
            Arrays.fill(diagonalCountsAzalan, 0);
            for (int i = 0; i < n; i++) {
                String line = readString();
                for (int j = 0; j < n; j++) {
                    map[i][j] = line.charAt(j);
                    if (map[i][j] == '#') {
                        blackCount++;
                    }
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (map[i][j] == '#') {
                        diagonalCountsArtan[i + j]++;
                    }
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (map[i][j] == '#') {
                        diagonalCountsAzalan[n - 1 + j - i]++;
                    }
                }
            }
            //check for 2x2
            int firstBlackX = -1;
            int firstBlackY = -1;
            for (int i = 0; i < n && firstBlackX < 0; i++) {
                for (int j = 0; j < n; j++) {
                    if (map[i][j] == '#') {
                        firstBlackX = i;
                        firstBlackY = j;
                        break;
                    }
                }
            }
            if (firstBlackX >=0  && firstBlackX < n - 1 && firstBlackY < n - 1 && blackCount == 4
                    && map[firstBlackX][ firstBlackY + 1] == '#'
                    && map[firstBlackX + 1][firstBlackY] == '#'
                    && map[firstBlackX + 1][firstBlackY+1] == '#'
            ) {
                out.println("YES");
                continue;
            }

            boolean flag = false;
            for(int i = 0; i < 2 * n - 1; i++){
                if(diagonalCountsArtan[i] + diagonalCountsArtan[i + 1] == blackCount){
                    flag = true;
                    break;
                }
                if(diagonalCountsAzalan[i] + diagonalCountsAzalan[i + 1] == blackCount){
                    flag = true;
                    break;
                }
            }
            if(flag){
                out.println("YES");
            }
            else{
                out.println("NO");
            }



        }
    }

}