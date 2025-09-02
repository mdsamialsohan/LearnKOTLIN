fun main()
{
    val num = listOf(1,2,3,4,5)
    val square = num.map { it * it } // map Transform each element.
    println(square)

    /*
    filter - Keep only elements matching a condition.
    */
    val nums = mutableListOf(1, 2, 3, 4, 5)
    val evens = nums.filter { it % 2 == 0 }
    println(evens)     // [2, 4]

    /*
    forEach - Apply an action to each element.
     */
    val names = listOf("Alice", "Bob", "Charlie")
    names.forEach { println("Hello, $it!") }

    /*
    reduce - Combine all elements into one (without initial value).
     */
    val sum = nums.reduce { acc, n -> acc + n }
    println(sum)   // 15
    /*
    fold - Like reduce, but starts with an initial value.
     */
    val product = nums.fold(1) { acc, n -> acc * n }
    println(product)   // 120
    /*
    groupBy - Group elements by some property.
     */
    val words = listOf("apple", "banana", "apricot", "blueberry")
    val grouped = words.groupBy { it.first() }
    println(grouped)
// {a=[apple, apricot], b=[banana, blueberry]}

    //flatMap
    //Flatten nested lists.
    val nested = listOf(listOf(1,2), listOf(3,4), listOf(5))
    val flat = nested.flatMap { it }
    println(flat)   // [1, 2, 3, 4, 5]

    //any / all / none
    //Check conditions quickly.

    println(nums.any { it > 3 })   // true
    println(nums.all { it > 0 })   // true
    println(nums.none { it < 0 })  // true

    nums.add(0)
    println(nums)
    println(nums.sorted()) // sorting

    println(nums.sortedBy { it % 2 }) //Sort by selector
}