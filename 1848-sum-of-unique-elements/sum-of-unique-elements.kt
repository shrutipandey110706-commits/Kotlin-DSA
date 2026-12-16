class Solution {
    fun sumOfUnique(nums: IntArray): Int {
        var total = 0
        for (i in nums){
            if (nums.count{it==i}==1){ //nums.count{it==i}= how many times i apperars ==1) then check wherther the count is equal to one or not then 
                total+=i
            }
        }
        return total
    }
}
