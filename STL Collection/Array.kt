//Arrays (like C++ arrays / vectors but fixed size)
fun main()
{
    val array = arrayOf(1,2,3,4,5)
    println(array[2])
    for(ar in array)
        println(ar)
    val intArr = intArrayOf(1, 2, 3)
    println(intArr[2])
    intArr[0] = 10
    println(intArr[0])

    println("Size of inArr is = ${intArr.size}")
    println(intArr.get(2))
    intArr.forEach { print("$it ") }
println()


    //If you use arrayOf(1, 2, 3), the result is not IntArray, but Array<Int>:
    //Array<Int> → Each element is a boxed Integer object (extra memory, slower).
    //IntArray → Stores primitive int values (compact, fast, similar to Java int[]).

    val a = arrayOf(1, 2, 3)  // Type: Array<Int> boxed
    val b = intArrayOf(1, 2, 3) // Type: IntArray - primitive

    // transforms each element of the collection and returns a new list.

    val numbers = arrayOf(1, 2, 3, 4, 5)

    // Square each number
    val squared = numbers.map { it * it }

    println(squared) // [1, 4, 9, 16, 25]

    //filter
   // Keeps only elements that match a condition.
    // Keep even numbers
    val evens = numbers.filter { it % 2 == 0 }

    println(evens) // [2, 4]

    //sum
   // Directly sums numbers in a collection (works with numeric types).


    val total = numbers.sum()

    println(total)

    //If you need a custom sum (e.g., sum of squares):

    val sumOfSquares = numbers.sumOf { it * it }

    println(sumOfSquares) // 55

   // reduce

    //Accumulates values using an operation, starting with the first element.

    //val numbers = arrayOf(1, 2, 3, 4, 5)

   // Sum using reduce
    val sum = numbers.reduce { acc, elem -> acc + elem }

    println(sum) // 15

   // If the array is empty, reduce will throw an exception.

   // fold

    //Similar to reduce, but you provide an initial value. Safer for empty arrays.

   // val numbers = arrayOf(1, 2, 3, 4, 5)

// Sum with initial value 10
    val sumWithInit = numbers.fold(10) { acc, elem -> acc + elem }

    println(sumWithInit) // 25

    //Key differences between reduce and fold:
    //
    //reduce → no initial value, starts with first element.
    //
    //fold → you provide an initial value (useful if you want a custom starting point or handle empty arrays gracefully).


    // map + filter + sum

   // Square all numbers, keep only those greater than 10, and sum them:
    val number = arrayOf(1, 2, 3, 4, 5, 6)
    val result = number
        .map { it * it }       // [1, 4, 9, 16, 25, 36]
        .filter { it > 10 }    // [16, 25, 36]
        .sum()                 // 77

    println(result)

    //Convert to strings after processing:

    val res = number
        .map { it * it }            // [1, 4, 9, 16, 25, 36]
        .filter { it % 2 == 0 }     // [4, 16, 36]
        .joinToString(", ")

    println(res)
}