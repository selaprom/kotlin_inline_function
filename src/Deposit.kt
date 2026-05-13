
abstract class Deposit(){
    var transactionId:String = ""
    abstract fun doDeposit()
    abstract fun doWithdraw()


}
class Service:Deposit() {
    override fun doDeposit() {
        TODO("Not yet implemented")
    }

    override fun doWithdraw() {
        TODO("Not yet implemented")
    }
}
fun main(){}
