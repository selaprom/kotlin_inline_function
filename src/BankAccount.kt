enum class Gender{
    MALE,FEMALE
}

class BankAccount(val id:String,val name: String,val gender: Gender,val balance:Double,val transactionId:String) {
   var transferType =""
    init {
      transferType=  checkTypeTransaction(transactionId)
    }
    fun checkTypeTransaction(id: String): String=when(id){
        "001"->"BAKONG"
        "002"->"fUND TRANSFER"
        "003"->"OVER SEA"
        else -> "Invalid transaction ID"
    }
    fun InfoToString()="id: $id, name: $name, gender: $gender, balance: $balance, transactionId: $transactionId"

}
fun main(){
    val sela_acc=BankAccount("001","Sela",Gender.MALE,1000.0,"001")

    println(sela_acc.InfoToString())
    println("Transaction Type: ${sela_acc.transferType}")

}
