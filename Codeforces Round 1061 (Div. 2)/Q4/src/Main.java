import java.io.*;
import java.util.*;

public class Main implements Runnable {

    BufferedReader in;
    PrintWriter out;
    StringTokenizer tok = new StringTokenizer("");

    static final int MAX = 2* 200005;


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

    int[] getAnswer(Set<Integer> belongsInMyGroup, int[] myBitsSoFar, int n,int currentBit) throws IOException {
        if(belongsInMyGroup.size() == 0){
            if(binaryToInt(myBitsSoFar)+ (1<<currentBit) > n)
            return myBitsSoFar;
            else{
                myBitsSoFar[currentBit] = 1;
                return  myBitsSoFar;
            }
        }
            Set<Integer> ones = new HashSet<>();
            Set<Integer> zeroes = new HashSet<>();
            int numberOfOnes = 0;
            int numberOfZeroes = 0;
            for(int i = 1; i <= n; i++){
                boolean matchesMyBitsSoFar = true;
                for(int j = 0; j < currentBit; j++){
                    if( ((i >> j) & 1) != myBitsSoFar[j]){
                        matchesMyBitsSoFar = false;
                        break;
                    }
                }
                if(matchesMyBitsSoFar){
                    if (((i >> currentBit) & 1) == 1){
                        numberOfOnes++;
                    }
                    else{
                        numberOfZeroes++;
                    }
                }
            }
            for(Integer myGroupMember: belongsInMyGroup){
                if(sendQuery(currentBit,myGroupMember) == 1){
                    ones.add(myGroupMember);
                }
                else{
                    zeroes.add(myGroupMember);
                }
            }
            if(numberOfOnes == ones.size()){
                myBitsSoFar[currentBit] = 0;
                return getAnswer(zeroes,myBitsSoFar,n,currentBit + 1);
            }
            else{
                myBitsSoFar[currentBit] = 1;
                return getAnswer(ones,myBitsSoFar,n,currentBit + 1);
            }

    }


    void solve() throws IOException {
        int t = readInt();
        for (int problem = 0; problem < t; problem++){
            int n = readInt();
            Set<Integer> belongsInMyGroup = new HashSet<>();
            for(int i = 1; i < n; i++){
                belongsInMyGroup.add(i);
            }
            int[] answerArray = getAnswer(belongsInMyGroup,new int[30],n,0);
            long answer = binaryToInt(answerArray);

            out.println("! " + answer);
            out.flush();
        }
    }

}