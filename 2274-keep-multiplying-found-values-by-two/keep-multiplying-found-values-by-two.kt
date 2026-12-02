class Solution {
    fun findFinalValue(nums: IntArray, original: Int): Int {
        var ans = original

        while (ans in nums) {
            ans *= 2
        }

        return ans
    }
}