import java.util.*;

public class InverseSuffixArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] sa = new int[n];

        for (int i = 0; i < n; i++) {
            sa[i] = sc.nextInt() - 1; // convert to 0-based
        }

        String result = buildStringFromSA(sa, n);
        System.out.println(result);
    }

    static String buildStringFromSA(int[] sa, int n) {
        int[] rank = new int[n];

        // Build rank array
        for (int i = 0; i < n; i++) {
            rank[sa[i]] = i;
        }

        char[] s = new char[n];
        s[sa[0]] = 'a';

        for (int i = 1; i < n; i++) {
            int prev = sa[i - 1];
            int curr = sa[i];

            // Check next suffix ranks
            int prevNextRank = (prev + 1 < n) ? rank[prev + 1] : -1;
            int currNextRank = (curr + 1 < n) ? rank[curr + 1] : -1;

            if (prevNextRank > currNextRank) {
                // must increase character
                if (s[prev] == 'z') {
                    return "-1"; // exceeded alphabet
                }
                s[curr] = (char) (s[prev] + 1);
            } else {
                // can keep same character
                s[curr] = s[prev];
            }
        }

        return new String(s);
    }
}
