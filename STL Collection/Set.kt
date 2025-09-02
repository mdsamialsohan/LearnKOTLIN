//Set (like set in C++ STL)
//Set
//
//Unordered (except LinkedHashSet or SortedSet) → no guaranteed order.
//
//Unique elements only → automatically removes duplicates.
//
//No index access → can only iterate through elements.
//
//Mutable version: MutableSet → supports adding/removing elements, but uniqueness is enforced.

// Since Set has no order, operations like first(), last(), or index-based access aren’t available unless you convert to a List.

//Immutable Set: setOf(...) → read-only
//Mutable Set: mutableSetOf(...) → add/remove allowed
fun main(){

    val set = setOf(1,2,3,4)
    val set2 = setOf<Char>('a','b','c','d','e')
    val mset = mutableSetOf(1,2,3)
    val mset2  : MutableSet<Int> = mutableSetOf()
    if( set.contains(4)) //Check if element exists
        println("5 available")
    else
        println("not available")
    if(mset2.isEmpty()) // check emptyness
        println("Empty")
    if(set2.isNotEmpty())
        println("not Empty")
    println("Size of mset is ${mset.size}")

    //Mutable Set Functions
    mset.add(4)
    println(mset)
    mset.remove(3)
    println(mset)
    mset.clear()
    println(mset)
    // filter: keep only even numbers
    val evens = set.filter { it % 2 == 0 }
    println("Filter evens: $evens") // [2,4]

    // map: square each number
    val sets = setOf(-10,2,3,4)
    val squares = sets.map { it * it }
    println("Squares: $squares") // [100, 4, 9, 16]

    // forEach: print each element
    print("ForEach: ")
    sets.forEach { print("$it ") }
    println()

    val grouped = set.groupBy { if (it % 2 == 0) "Even" else "Odd" }
    println("GroupBy: $grouped")
    // {Odd=[5, 1, 3], Even=[2, 8]}

    // sorted: returns a List (not Set) sorted
    val sorted = squares.sorted()
    println("Sorted: $sorted") // [4, 9, 16, 100]

   // sorted() / sortedDescending() return a List, not a Set.
    // sortedDescending: reverse order
    val sortedDesc = squares.sortedDescending()
    println("Sorted Desc: $sortedDesc") //[100, 16, 9, 4]

    val set4 = setOf(1,5,3,2,7)
    val sortedSet = set4.toSortedSet()
    println("SortedSet: $sortedSet")

    // if you want a sorted Set, use toSortedSet().
    println(set4.toSortedSet())
}