package src;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

public class _2070C implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");
    static final int MAX = 3* 100000;
    long[] numbers = new long[MAX + 4];
    String colors;

    public static void main(String[] args) {
        new Thread(null, new _2070C(), "", 256 * (1L << 20)).start();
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

    int[] arrayCikar
            (int[] a, int[] b){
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
    int binarySearch(long[] list, int eleman,int length) {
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
        if(list[l + 1] == eleman){
            return l+1;
        }
        return l;
    }

    public class SegmentTreeNode {
        int l, r;
        int maxIndexInRange;          // index of max 'numbers' among positions with given color; -1 if none
        SegmentTreeNode leftNode, rightNode;

        SegmentTreeNode build(int l, int r, char color) {
            SegmentTreeNode node = new SegmentTreeNode();
            node.l = l; node.r = r;
            if (l == r) {
                node.maxIndexInRange = (colors.charAt(l) == color) ? l : -1;
                return node;
            }
            int mid = (l + r) >>> 1;
            node.leftNode  = build(l, mid, color);
            node.rightNode = build(mid + 1, r, color);

            int L = node.leftNode.maxIndexInRange;
            int R = node.rightNode.maxIndexInRange;

            if (L == -1) node.maxIndexInRange = R;
            else if (R == -1) node.maxIndexInRange = L;
            else node.maxIndexInRange = (numbers[L] >= numbers[R]) ? L : R;

            return node;
        }
        int getMaxIndexInRange(int l, int r){
            // completely in
           if( l <= this.l && r >= this.r){
                return this.maxIndexInRange;
           }
           if(l > this.r || r < this.l){
               return -1;
           }
            int L = this.leftNode.getMaxIndexInRange(l,r);
            int R = this.rightNode.getMaxIndexInRange(l,r);

            if (L == -1) return R;
            else if (R == -1) return L;
            else return (numbers[L] >= numbers[R]) ? L : R;
        }
    }

    public class Pair {
        int l, r;
        Pair(int l, int r) {
            if (r < l) throw new IllegalArgumentException("r must be ≥ l");
            this.l = l;
            this.r = r;
        }
        @Override
        public String toString() {
            return "(" + l + "," + r + ")";
        }
    }

    public int getFirstBlue(int l, int r){
        for(int i = l; i <= r; i++){
            if(colors.charAt(i) == 'B'){
                return i;
            }
        }
        return -1;
    }
    public int getLastBlue(int l, int r){
        for(int i = r; i >= l; i--){
            if(colors.charAt(i) == 'B'){
                return i;
            }
        }
        return -1;
    }

    public long getNumber(int i){
        return i<0?0:numbers[i];
    }

    public long getIntervalCost(int l, int r,SegmentTreeNode root){
        return getNumber(root.getMaxIndexInRange(l,r));
    }

    public Pair minimizedCost(Pair pair,SegmentTreeNode rootBlue,SegmentTreeNode rootRed){
        int l = pair.l;
        int r = pair.r;
        int maxBlueIndex = rootBlue.getMaxIndexInRange(l,r);
        int maxBRedIndex = rootRed.getMaxIndexInRange(l,r);
        int maxSecondBlueIndex = maxBlueIndex > maxBRedIndex? rootBlue.getMaxIndexInRange(l,maxBRedIndex) : rootBlue.getMaxIndexInRange(maxBRedIndex,r);
        // 2. mavi yoksa, tek basina maxBlue'yu dondur.
        if(maxSecondBlueIndex == -1){
            pair.l = maxBlueIndex;
            pair.r = maxBlueIndex;
            return pair;
        }
        while(getNumber(maxBRedIndex) > getNumber(maxSecondBlueIndex)){
            if(maxBRedIndex > maxSecondBlueIndex){

            }
        }
        return null;
    }



    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            int n = readInt();
            int k = readInt();
            colors = readString();
            for(int i = 0; i < n; i++){
                numbers[i] = readLong();
            }
            SegmentTreeNode rootBlue = new SegmentTreeNode().build(0, n - 1,'B');
            SegmentTreeNode rootRed = new SegmentTreeNode().build(0, n - 1,'R');
            if(k == 0){
                out.println(getNumber(rootBlue.maxIndexInRange));
            }

            PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingLong(node -> getNumber(rootRed.getMaxIndexInRange(node.l,node.r))));


            int firstBIndex = getFirstBlue(0,n-1); int lastBIndex = getLastBlue(0,n-1);
            // breaks if rootRed.getMaxIndexInRange(firstBIndex,lastBIndex) return -1., no REDs in between.
            Pair firstInterval = new Pair(firstBIndex,lastBIndex);
            pq.add(firstInterval);
            k--;
            while(k > 0){
                Pair current = pq.peek();
                if(getIntervalCost(current.l,current.r,rootRed) == 0){
                    break;
                }
                else{
                    int rMaxIndex = rootRed.getMaxIndexInRange(current.l,current.r);
                    int firstSectionLastBlue = getLastBlue(current.l,rMaxIndex);
                    int secondSectionFirstBlue = getFirstBlue(rMaxIndex + 1, current.r);
                    pq.poll();
                    pq.add(new Pair(current.l, firstSectionLastBlue));
                    pq.add(new Pair(secondSectionFirstBlue, current.r));
                    k--;
                }
            }


        }
    }

}