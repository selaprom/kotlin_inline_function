abstract class Math(){
    abstract fun findMax(a:Int, b:Int):Int
    abstract fun findAverage(a:Int, b:Int,c: Int): Int
}
class Calculate:Math(){
    override fun findMax(a: Int, b: Int): Int {
        if (a > b) {
            return a
        }
        return b
    }

    override fun findAverage(a: Int, b: Int, c: Int): Int {
        return (a+b+c)/3
    }
}
fun main(){
    val obj = Calculate()
    val resultMax=obj.findMax(2,3)
    println("resultMax=$resultMax")
    val resultAverage=obj.findAverage(2,4,6)
    println("resultAverage=$resultAverage")
}