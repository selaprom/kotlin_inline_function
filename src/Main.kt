import kotlin.system.measureTimeMillis

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val fuel=1000000
    val timeTaken1 = measureTimeMillis {
        repeat(fuel) {
            car1 {
                repeat(fuel) {}
            }
        }
    }

    val timeTaken2 = measureTimeMillis {
        repeat(fuel) {
            car2 {
                repeat(fuel) {}
            }
        }
    }
    println("Time taken inline function: ===> $timeTaken1")
    println("Time taken noinline function: ===> $timeTaken2")

}
inline fun car1(time:()->Unit){
    time()
}

inline fun car2(noinline time:()->Unit){
    time()
}