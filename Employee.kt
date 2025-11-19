package data

//Inheritance
open class Employee(val name: String) {
    //function overiding
    open fun sayHello(name: String) {
        println("Hello $name, My Name is ${this.name}")
    }
}
//Final function overiding
open class Manager(name: String) : Employee(name) {
    final override fun sayHello(name: String) {
        println("Hello $name, My Name is Manager ${this.name}")
    }
}

class SuperManager(name: String) : Manager(name) {
    //ERROR
    //override fun sayHello(name: String) {
    //    println("Hello $name, My Name is Super Manager $this.name")
    //}
}

class VicePresident(name: String) : Employee(name) {
    override fun sayHello(name: String) {
        println("Hello $name, My Name is Vice President ${this.name}")
    }
}