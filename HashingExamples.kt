fun containsDuplicate(nums: IntArray): Boolean {
    val seen = HashSet<Int>()
    return nums.any { !seen.add(it) }
}

fun twoSum(nums: IntArray, target: Int): IntArray {
    val indexByValue = HashMap<Long, Int>()
    for ((index, value) in nums.withIndex()) {
        val needed = target.toLong() - value
        // Look up first so a number can only pair with an earlier index.
        val earlierIndex = indexByValue[needed]
        if (earlierIndex != null) return intArrayOf(earlierIndex, index)
        indexByValue[value.toLong()] = index
    }
    return intArrayOf()
}

fun main() {
    println(containsDuplicate(intArrayOf(4, 2, 4)))
    println(containsDuplicate(intArrayOf(4, 2, 7)))
    println(twoSum(intArrayOf(3, 3), 6).contentToString())
}
