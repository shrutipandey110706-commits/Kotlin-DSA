class Solution {
    fun countSeniors(details: Array<String>): Int {
        var count =0
        for(passenger in details){
            val age =passenger.substring(11,13).toInt()

            if (age > 60){
                count++
            }


        }
        return count
    }
}