package id.ac.itera.laporkampus

class Greeting {
    private val platform = namaPlatform()

    fun greet(): String {
        return sayHello(platform)
    }
}