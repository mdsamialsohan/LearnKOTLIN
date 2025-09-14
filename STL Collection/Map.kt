fun main()
{
    //Map (like map / unordered_map in C++ STL)
    //Immutable Map: mapOf(key to value, ...) → read-only
    //
    //Mutable Map: mutableMapOf(key to value, ...) → add/update/remove allowed
    val map = mapOf(1 to "One", 2 to "Two")
    val mmap = mutableMapOf(1 to "One", 2 to "Two")
    println(mmap) //{1=One, 2=Two}
    println(map[2]) //map[key] - two - Get value by key
    //get(key) - Get value by key (returns null if missing)
    println(mmap.get(2)) //one

    //getOrDefault(key, default) - Get value or default
    println(mmap.getOrDefault(4,"Not available"))

    //containsKey(key) - Check if key exists
    println(mmap.containsKey(4)) //false

    //containsValue(value) - Check if value exists
    println(map.containsValue("Two")) //true
    //keys - Get all keys
    println(map.keys)
    //values - Get all values
    println(map.values)

    //isEmpty() / isNotEmpty() - Check emptiness

    println(map.isEmpty()) // false

    //size - Number of entries
     println(map.size)

//Mutable Map Functions
//Function	Description
//put(key, value)	 - Add or update entry
//remove(key)	 -  Remove entry by key
//clear()	- Remove all entries
    mmap.put(3,"Three")
    println(mmap)
    mmap.remove(2)
    println(mmap)
    mmap.clear()
    println(mmap)

    //Higher-Order Functions
    val users = mapOf(
        1 to "Alice",
        2 to "Bob",
        3 to "Charlie",
        4 to "David"
    )
    println(users)


    // mapKeys { } → Transform keys
    val newKeys = users.mapKeys { (id, _) -> "User$id" }
    println(newKeys)
    // {User1=Alice, User2=Bob, User3=Charlie, User4=David}


    //mapValues { } → Transform values

    val upperNames = users.mapValues { (_, name) -> name.uppercase() }
    println(upperNames)
    // {1=ALICE, 2=BOB, 3=CHARLIE, 4=DAVID}

    //filterKeys { } → Keep only certain keys
    val evenKeys = users.filterKeys { it % 2 == 0 }
    println(evenKeys)
    // {2=Bob, 4=David}

    //filterValues { } → Keep only certain values
    val namesWithA = users.filterValues { it.contains("a", ignoreCase = true) }
    println(namesWithA)
    // {1=Alice, 3=Charlie, 4=David}

    //forEach { key, value -> } → Iterate entries

    users.forEach { (id, name) ->
        println("ID: $id -> Name: $name")
    }
    /*
    ID: 1 -> Name: Alice
    ID: 2 -> Name: Bob
    ID: 3 -> Name: Charlie
    ID: 4 -> Name: David
    */

    //entries → Access key-value pairs

    for (entry in users.entries) {
        println("${entry.key} = ${entry.value}")
    }
    /*
    1 = Alice
    2 = Bob
    3 = Charlie
    4 = David
    */
}