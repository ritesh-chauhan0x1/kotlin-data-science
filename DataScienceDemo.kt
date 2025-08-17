// Kotlin Data Science Example (DataScienceDemo.kt)
import kotlin.math.*

fun mean(data: List<Double>) = data.sum() / data.size
fun std(data: List<Double>): Double {
    val m = mean(data)
    return sqrt(data.map { (it - m).pow(2) }.sum() / data.size)
}

fun main() {
    val data = List(100) { Math.random() * 100 }
    println("Data: $data")
    println("Mean: ${mean(data)}")
    println("Std: ${std(data)}")
    println("Min: ${data.minOrNull()}")
    println("Max: ${data.maxOrNull()}")
    val above50 = data.count { it > 50 }
    println("Count > 50: $above50")
    val sorted = data.sorted()
    println("Top 5: ${sorted.takeLast(5)}")
    println("Bottom 5: ${sorted.take(5)}")
}
