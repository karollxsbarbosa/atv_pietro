fun main() {
    for (i in 1..100) {
        if (i % 3 == 0) {
            println("$i batata ")
        }
        if (i % 5 == 0) {
            println("$i quente ")
        }
        if (i % 7 == 0) {
            println("$i batataquente ")
        }
    }
}