import java.util.HashMap;
import java.util.Map;

public class A4 {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int currentSum = 0;
        Map<Integer, Integer> prefixSumFreq = new HashMap<>();
        prefixSumFreq.put(0, 1);

        for (int num : nums) {
            currentSum += num;

            if (prefixSumFreq.containsKey(currentSum - k)) {
                count += prefixSumFreq.get(currentSum - k);
            }

            prefixSumFreq.put(currentSum, prefixSumFreq.getOrDefault(currentSum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        A4 solver = new A4();
        
        int[] nums1 = {1, 1, 1};
        int k1 = 2;
        System.out.println(solver.subarraySum(nums1, k1));

        int[] nums2 = {1, -1, 0};
        int k2 = 0;
        System.out.println(solver.subarraySum(nums2, k2));
    }
}