import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    static final int MAX = 200000;
    long[] numbers = new long[MAX+3];
    Integer[] sortedIndices = new Integer[MAX+3];
    long[] nodes = new long[MAX+3];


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

    static long min(long... vals) {
        long res = Long.MAX_VALUE;
        for (long v : vals) res = Math.min(res, v);
        return res;
    }

    static long max(long... vals) {
        long res = Long.MIN_VALUE;
        for (long v : vals) res = Math.max(res, v);
        return res;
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

    public class Interval {
        long min;
        long max;

        public Interval(long b, long c) {
            this.min = b;
            this.max = c;
        }

        public long getMax() {
            return max;
        }

        public long getMin() {
            return min;
        }
    }

    public class SegmentTreeMax{
        int left;
        int right;
        int maxIndex;
        SegmentTreeMax leftNode;
        SegmentTreeMax rightNode;

        public SegmentTreeMax(int left, int right) {
            this.left = left;
            this.right = right;
            if(left == right){
                this.maxIndex = left;
            }
            else{
                this.leftNode = new SegmentTreeMax(left,(left + right)/2);
                this.rightNode = new SegmentTreeMax((left+right)/2+1,right);
                this.maxIndex = nodes[this.leftNode.maxIndex] > nodes[this.rightNode.maxIndex]? this.leftNode.maxIndex:this.rightNode.maxIndex;
            }
        }

        public int getMaxIndex(int L, int R) {
            if (R < this.left || L > this.right) {
                return -1;
            }
            if (L <= this.left && this.right <= R) {
                return this.maxIndex;
            }
            int leftMaxIdx = (this.leftNode != null) ? this.leftNode.getMaxIndex(L, R) : -1;
            int rightMaxIdx = (this.rightNode != null) ? this.rightNode.getMaxIndex(L, R) : -1;

            if (leftMaxIdx == -1) return rightMaxIdx;
            if (rightMaxIdx == -1) return leftMaxIdx;
            return (nodes[leftMaxIdx] >= nodes[rightMaxIdx])
                    ? leftMaxIdx
                    : rightMaxIdx;
        }
    }

    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            long n =readLong();
            for(int i = 0; i < n; i++){
                numbers[i] = readLong();
                sortedIndices[i] =  i;
            }
            if(n == 2){
                out.println(Math.max(numbers[0],numbers[1]));
                continue;
            }
            Arrays.sort(sortedIndices,0,(int)n, (i1, i2) -> Long.compare(numbers[i2], numbers[ i1]));
            int maxIndex = sortedIndices[0];
            int counter = 0;
            for(int i = (maxIndex + 1); i <n; i++){
                nodes[counter++] =numbers[i];
            }
            for(int i = 0; i <maxIndex; i++){
                nodes[counter++] = numbers[i];
            }
            counter--;
            SegmentTreeMax root = new SegmentTreeMax(0,counter);

            long answer = getAnswer(0,counter,root);
            out.println(answer + numbers[maxIndex]);
        }
    }

    private long getAnswer(int left,int right,SegmentTreeMax root) {
        int size = right - left + 1;
        if(size == 1){
            return 0;
        }
        if(size == 2){
            return Math.max(nodes[left],nodes[right]);
        }
        int maxIndex = root.getMaxIndex(left,right);
        long leftSolution = 0L;
        long rightSolution = 0L;
        if(maxIndex != left){
            leftSolution = getAnswer(left,maxIndex - 1,root) + nodes[maxIndex];
        }
        if(maxIndex!= right){
            rightSolution = getAnswer(maxIndex +1,right,root) + nodes[maxIndex];
        }
        return leftSolution + rightSolution;
    }

}