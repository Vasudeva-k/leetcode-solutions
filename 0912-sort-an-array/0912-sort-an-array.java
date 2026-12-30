class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums; // 1. Added missing return statement
    }

    static void mergeSort(int[] nums, int low, int high) {
        if (low >= high) { // 2. Added base case to stop recursion
            return;
        }
        int mid = low + (high - low) / 2;
        mergeSort(nums, low, mid);
        mergeSort(nums, mid + 1, high);
        merge(nums, low, mid, high);
        // 3. Removed 'return nums;' from void method
    }

    static void merge(int[] nums, int low, int mid, int high) {
        int i = low;
        int j = mid + 1;
        int k = low;
        int[] b = new int[nums.length];

        while (i <= mid && j <= high) {
            if (nums[i] <= nums[j]) {
                b[k] = nums[i];
                i++;
            } else {
                b[k] = nums[j];
                j++; // 4. Added missing j++ increment
            }
            k++;
        }

        while (i <= mid) {
            b[k] = nums[i];
            i++;
            k++;
        }

        while (j <= high) { // 5. Fixed condition from 'j <= mid' to 'j <= high'
            b[k] = nums[j];
            j++;
            k++;
        }

        for (int x = low; x <= high; x++) {
            nums[x] = b[x];
        }
    }
}
