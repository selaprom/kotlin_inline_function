interface SmartPhone{
    var model: String
    var serialNumber: String
    var price: Double
    fun call()
    fun opencamera()
}

class Iphone: SmartPhone{
    override var model: String
        get() = "17 Prom Max"
        set(value) {}
    override var serialNumber: String
        get() = "jfkaf03245455"
        set(value) {}
    override var price: Double
        get() = 1500.0
        set(value) {}

    override fun call() {
        println("I am called")
    }

    override fun opencamera() {
        println("I am opencamera")
    }
    fun showInfo(){
        println("$model, $serialNumber, $price")
    }
}

fun main() {

val iphone = Iphone()
    iphone.call()
    iphone.opencamera()
    iphone.showInfo()
    iphone.model="12ProMax"
    iphone.showInfo()

}