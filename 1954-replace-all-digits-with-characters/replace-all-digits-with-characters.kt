
class Solution {
    fun replaceDigits(s: String): String {
        val result = StringBuilder(s)

        for (i in s.indices) {
            if (i % 2 != 0) {
                val shift = s[i] - '0'
                result[i] = (s[i - 1].code + shift).toChar()
            }
        }

        return result.toString()
    }
}
