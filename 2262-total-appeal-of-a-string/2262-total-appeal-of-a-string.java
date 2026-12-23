
class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long result = 0;
        long appeal = 0;

        for (int i = 0; i < s.length(); i++) {

            int index = s.charAt(i) - 'a';

            appeal += i - last[index];

            last[index] = i;

            result += appeal;
        }

        return result;
    }
}
