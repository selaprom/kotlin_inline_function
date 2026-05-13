class Account(private val firstName: String,private val lastName: String) {

   private var  balance: Double = 0.0
   private var accNumber: String = ""

    constructor(
        firstName: String,
        lastName: String,
        balance: Double,
        accNumber: String
    ) : this(firstName, lastName) {
//        this.balance = balance
//        this.accNumber = accNumber


    }

    fun getFirstName(): String {
        return firstName
    }

    fun getLastName(): String {
        return lastName
    }

    fun getBalance(): Double {
        return balance
    }

    fun getAccNumber(): String {
        return accNumber
    }



    fun setBalance(balance: Double) {
        this.balance = balance
    }


    fun  info()="$accNumber, $firstName $lastName, $balance "
}
class Transaction()


fun main() {
    val object1 = Account("John", "Smith", 1000.0, "001")
    println(object1.info())



}
