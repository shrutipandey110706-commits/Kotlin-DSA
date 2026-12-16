class Solution {
    fun sumOfUnique(nums: IntArray): Int {
        var total = 0
        for (i in nums){
            if (nums.count{it==i}==1){
                total+=i
            }
        }
        return total
    }
}