import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int x : nums) {
            List<Integer> cur = new ArrayList<>();
            while (x != 0) {
                cur.add(x % 10);
                x /= 10;
            }
            for (int j = cur.size() - 1; j >= 0; j--) {
                list.add(cur.get(j));
            }
        }

        return list.stream().mapToInt(x -> x).toArray();
    }
}