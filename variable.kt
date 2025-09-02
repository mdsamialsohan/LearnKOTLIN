fun main()
{
    var string = "Sohan" // variable declared with var can be changed and modify.
    val nbr = 123 // variables declared with val can not be modified or changed.
    println(string)
    println(nbr)
    //var can be changed but need assign same data type
    println("Hello "+string)
    /*You can also declare a variable without assigning the value,
    and assign the value later.
     However, this is only possible when you specify the type*/
    val name: String
    name = "Samial "
    println(name)

    // only + between to string variable can add them
    var fullName = name+string
    println(fullName)

   /* A variable can have a short name (like x and y) or
   more descriptive names (age, sum, totalVolume).

    The general rule for Kotlin variables are:

    Names can contain letters, digits, underscores, and dollar signs
    Names should start with a letter
            Names can also begin with $ and _ (but we will not use it in this tutorial)
    Names are case sensitive ("myVar" and "myvar" are different variables)
    Names should start with a lowercase letter and it cannot contain whitespace
            Reserved words (like Kotlin keywords, such as var or String) cannot be used as names

*/
}