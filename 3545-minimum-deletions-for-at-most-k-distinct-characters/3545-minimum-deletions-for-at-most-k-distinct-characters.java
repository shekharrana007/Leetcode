
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                list.add(freq[i]);
            }
        }

        Collections.sort(list);

        int deletions = 0;
        int distinct = list.size();

        for (int i = 0; distinct > k; i++) {
            deletions += list.get(i);
            distinct--;
        }

        return deletions;
    }
}
