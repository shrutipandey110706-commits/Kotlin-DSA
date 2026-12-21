
class Solution {
    fun countMatches(items: List<List<String>>, ruleKey: String, ruleValue: String): Int {
        var count = 0

        for (item in items) {
            val value = when (ruleKey) {
                "type" -> item[0]
                "color" -> item[1]
                "name" -> item[2]
                else -> ""
            }

            if (value == ruleValue) {
                count++
            }
        }

        return count
    }
}
