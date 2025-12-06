import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    static final int MAX = 200000;
    long[] numbers = new long[MAX+6];
    long[] monsters = new long[MAX+6];
    long[] c = new long[MAX+6];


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

    public class Monster {
        long b;
        long c;

        public Monster(long b, long c) {
            this.b = b;
            this.c = c;
        }

        public long getC() {
            return c;
        }

        public long getB() {
            return b;
        }
    }
    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){

            int n =readInt();
            int m =readInt();
            PriorityQueue<Long> swords = new PriorityQueue<>();
            for(int i = 0; i < n; i++){
                swords.add(readLong());
            }
            for(int i = 0; i < m; i++){
                monsters[i] = readLong();
            }
            for(int i = 0; i < m; i++){
                c[i] = readLong();
            }
            PriorityQueue<Monster> monstersQ = new PriorityQueue<>(Comparator.comparingLong(Monster::getB));
            PriorityQueue<Monster> degenerates = new PriorityQueue<>(Comparator.comparingLong(Monster::getB));
            for(int i = 0; i < m; i++){
                if(c[i] == 0){
                    degenerates.add(new Monster(monsters[i],c[i]));
                }
                else{
                    monstersQ.add(new Monster(monsters[i],c[i]));
                }
            }
            while(!swords.isEmpty() && !monstersQ.isEmpty()){
                long currentSword = swords.poll();
                Monster currentMonster = monstersQ.peek();
                if(currentSword >= currentMonster.getB()){
                    monstersQ.poll();
                    swords.add(Math.max(currentSword, currentMonster.getC()));
                }
                else{
                    if(!degenerates.isEmpty() && currentSword >= degenerates.peek().getB()){
                        degenerates.poll();
                    }
                }
            }
            while(!swords.isEmpty() && !degenerates.isEmpty()){
                long currentSword = swords.poll();
                if(currentSword >= degenerates.peek().getB()){
                    degenerates.poll();
                }
            }
            out.println(m - monstersQ.size() - degenerates.size());

        }
    }

}