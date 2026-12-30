import java.util.Arrays;

/**
 * Module 03: Self-Checking Array & String Exercises (classic DSA foundations).
 */
public class Exercises {
    // 1. Reverse an int array in-place using two pointers
    static void reverseInPlace(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int tmp = arr[left];
            arr[left] = arr[right];
            arr[right] = tmp;
            left++;
            right--;
        }
    }

    // 2. Rotate array right by k positions in-place (reversal algorithm, O(n) time, O(1) space)
    static void rotateRight(int[] arr, int k) {
        if (arr.length == 0) return;
        k = ((k % arr.length) + arr.length) % arr.length;
        reverseRange(arr, 0, arr.length - 1);
        reverseRange(arr, 0, k - 1);
        reverseRange(arr, k, arr.length - 1);
    }

    private static void reverseRange(int[] arr, int l, int r) {
        while (l < r) {
            int t = arr[l];
            arr[l++] = arr[r];
            arr[r--] = t;
        }
    }

    // 3. Check if two ASCII strings are anagrams (ignoring case and spaces)
    static boolean areAnagrams(String a, String b) {
        int[] freq = new int[26];
        for (char c : a.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') freq[c - 'a']++;
        }
        for (char c : b.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') freq[c - 'a']--;
        }
        for (int count : freq) {
            if (count != 0) return false;
        }
        return true;
    }

    // 4. Run-length encode string: "aaabbc" -> "a3b2c1" (return original if not shorter)
    static String compress(String s) {
        if (s.isEmpty()) return s;
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        return sb.length() < s.length() ? sb.toString() : s;
    }

    // 5. Kadane's Algorithm: maximum subarray sum in O(n)
    static int maxSubarraySum(int[] arr) {
        int best = arr[0], current = arr[0];
        for (int i = 1; i < arr.length; i++) {
            current = Math.max(arr[i], current + arr[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    // 6. Check if string is a palindrome ignoring non-alphanumeric chars and case
    static boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) {
        int[] r = {1, 2, 3, 4, 5};
        reverseInPlace(r);
        check("reverseInPlace", Arrays.equals(r, new int[]{5, 4, 3, 2, 1}));

        int[] rot = {1, 2, 3, 4, 5};
        rotateRight(rot, 2);
        check("rotateRight by 2", Arrays.equals(rot, new int[]{4, 5, 1, 2, 3}));

        check("areAnagrams('Dormitory', 'Dirty room')", areAnagrams("Dormitory", "Dirty room"));
        check("areAnagrams('Java', 'Lava') == false", !areAnagrams("Java", "Lava"));
        check("compress('aaabbbccccd') == 'a3b3c4d1'", "a3b3c4d1".equals(compress("aaabbbccccd")));
        check("compress('abc') == 'abc'", "abc".equals(compress("abc")));
        check("maxSubarraySum == 6", maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6);
        check("maxSubarraySum all negative == -1", maxSubarraySum(new int[]{-5, -1, -8}) == -1);
        check("isPalindrome('A man, a plan, a canal: Panama')", isPalindrome("A man, a plan, a canal: Panama"));
        check("isPalindrome('hello') == false", !isPalindrome("hello"));

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
