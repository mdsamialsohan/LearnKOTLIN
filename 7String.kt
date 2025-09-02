fun main()
{
    var name: String = "Kotlin"
    println(name)
    println(name[0]) // first element (H)
    println(name[2])
    // string length
    println(name.length)
    //uppercase() and lowercase()
    println(name.uppercase())
    println(name.lowercase())
    //compareTo() return 0 if match , even need to be same case
    println(name.compareTo("Kotlin"))
    //indexOf()
    //returns the index (the position) of the first occurrence of a specified text in a string
    var txt = "Please locate where 'locate' occurs!"
    println(txt.indexOf("locate"))

}
