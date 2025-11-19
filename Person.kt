package data.data

class Person {
    var firstname: String = ""
    var middlename: String? = null
    var lastname: String = ""

    //kode Function
    fun sayHello(name: String) {
        println("Hello $name, My Name is ${this.firstname}")
    }

    //function overloading dengan this
    fun sayHello(firstname: String, lastname: String) {
        println("Hello $firstname, $lastname, My Name is ${this.firstname}")
    }

    fun run() {
        println("I'm Run")
    }

    fun getFullName(): String {
        return "$firstname $middlename $lastname"
    }
}