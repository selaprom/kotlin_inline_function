class BankAcc(val accId:String,val accName:String,var balance:Double){

}

abstract class Deposite {
    abstract fun checkAccount(accounts: MutableList<BankAcc>, accId: String): BankAcc?
    abstract fun checkBalance(amount: Double): Boolean
    abstract fun addBalance( amount: Double,accId:String)
}


class Service1(val accounts:MutableList<BankAcc>):Deposite(){

    override fun checkAccount(accounts:MutableList<BankAcc>,accId:String):BankAcc?{
        for(obj in accounts){
            if(obj.accId==accId){
                return obj
            }
        }


        return null
    }
    override fun checkBalance(amount: Double): Boolean= amount>0

    override fun addBalance( amount: Double,accId:String){
        val check_acc= checkAccount(accounts,accId)
        if(check_acc==null){
            println("Account not found")
            return
        }
        val check_balance= checkBalance(amount)
        if(check_balance==false){
            println("Invalid account balance")
            return
        }
        println("Account Balance Befor Deposite:")
        println(" ${check_acc.accId}, ${check_acc.accName}, ${check_acc.balance}")
        check_acc.balance+=amount
        println("✅ Deposit Successful")
        println("Account: ${check_acc.accId} - ${check_acc.accName}")
        println("New Balance: ${check_acc.balance}")

    }
   // fun showInfo()="$accId, $accName $balance "
}

fun main() {
    val accounts = mutableListOf<BankAcc>(
        BankAcc("A001", "Sela Prom", 1500.0),
        BankAcc("A002", "Dara Kim", 2200.0),
        BankAcc("A003", "Sokha Ly", 1800.0),
        BankAcc("A004", "Vanna Chan", 3050.0),
        BankAcc("A005", "Pisey Nha", 2750.0),
        BankAcc("A006", "Rithy Heng", 990.0),
        BankAcc("A007", "Malis Tep", 4120.0),
        BankAcc("A008", "Kosal Eng", 1340.0),
        BankAcc("A009", "Sophy Yin", 2560.0),
        BankAcc("A010", "Bora Lim", 3210.0),
        BankAcc("A011", "Thida Sok", 2890.0),
        BankAcc("A012", "Chenda Nou", 760.0),
        BankAcc("A013", "Panha Chea", 5400.0),
        BankAcc("A014", "Nita Keo", 1999.0),
        BankAcc("A015", "Vichea Oum", 3500.0)
    )

    val obj1 =Service1(accounts)

    obj1.addBalance(200.0,"A001")

}