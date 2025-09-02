fun main()
{
    //In Kotlin, the type of a variable is decided by its value:
    val myName = "Sohan"
    val DoubleNum = 3.14
    val SingleChar = 'S'
    val mBoolean = true
    val mText = "Hello I am $myName"
    println(mText)
    //it is possible to specify the type if you want
    val myNum: Int = 5                // Int
    val myDoubleNum: Double = 5.99    // Double
    val myLetter: Char = 'D'          // Char
    val myBoolean: Boolean = true     // Boolean
    val myText: String = "Hello"      // String

    //Integer number
    /*
    In Kotlin (and Java), all integer types (Byte, Short, Int, Long) are signed.
    1 bit is reserved for the sign

    Kotlin Type	JVM Type	Bits	Bytes	Value Range
    Byte	    byte	    8	    1	    -128 to 127 or (2^7)
    Short	    short	    16	    2	    -32,768 to 32,767 or (2^15)
    Int	        int	        32	    4	    -2,147,483,648 to 2,147,483,647 or (2^31)
    Long	    long	    64	    8	    -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
    */
    val myNumByte : Byte = 127 // RANGE -128 T0 127
    val myNumShort: Short = 32767 // Range -32768 to 32767
    val myNumInt : Int = 2147483647 // Range -2147483648 to 2147483647
    val myNumLong : Long = 91500000000007L //RANGE -9223372036854775808 to 9223372036854775807
    //value with L to tell Kotlin that the literal is a Long (64-bit) instead of the default Int
    println(myNumLong)

    //Floating Point Types

    /*
     Kotlin Type	JVM Type	Bits	Bytes	Value Range (Approx)
        Float	        float	32	        4	±3.4E38 (7 digits precision)
        Double	        double	64	        8	±1.7E308 (15 digits precision)
    */
    var myFLoatNum: Float = 0.3F
    var myDouble: Double = 5.9

    //Scientific Numbers
    val myNum1: Float = 35E3F
    val myNum2: Double = 12E4
    println(myNum1)
    println(myNum2)

}