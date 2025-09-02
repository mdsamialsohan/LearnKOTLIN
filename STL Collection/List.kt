//List (like vector in C++)
//List
//
//Ordered → maintains the order of elements (insertion order).
//
//Allows duplicates → the same value can appear multiple times.
//
//Indexed access → you can get elements by index (list[0]).
//
//Mutable version: MutableList → supports adding/removing at specific positions.

fun main()
{
    val list = listOf(1,2,3,4,5,2) // Immutable List: listOf(...) → read-only
    //list size
    println(list.size)
    println(list.get(3)) // get index value
    println(list[4]) // index value
    if (list.contains(4)) println("4 available")
    println("4  at ${list.indexOf(4)} position") //index of element or -1
    println("Last index of 2 is ${list.lastIndexOf(2)}") //Last occurrence index
    if(list.isEmpty()) println("Empty") //Check if list is empty
    else println("not Empty")
    if (list.isNotEmpty()) println("Not Empty") //Check if list is not empty

    //Mutable List Functions
    val mlist = mutableListOf(1,3,2,3)
    println(mlist)
    mlist.add(4) //Append element
    println(mlist)
    mlist.add(2, 10) //Insert at index
    println(mlist)
    mlist.remove(3) //Remove first occurrence
    println(mlist)
    mlist.removeAt(1) //Remove element at index
    println(mlist)
    mlist.set(1,3) //Replace element at index
    println(mlist)
    mlist.clear() //Remove all elements
    println(mlist)
}