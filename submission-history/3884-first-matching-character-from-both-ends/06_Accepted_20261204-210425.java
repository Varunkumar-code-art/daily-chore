class Solution {
    public int firstMatchingIndex(String s) {
        char[] c = s.toCharArray();
        int left = 0;
        int right = c.length - 1;
        while (left < right) {
            if (c[left] == c[right]) {
                return left;
            }
            left++;
            right--;
        }
        return left == right ? left : -1;
    }
}