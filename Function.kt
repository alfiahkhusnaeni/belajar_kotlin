package app

import data.data.Person

fun main() {
    val alfi = Person()
    alfi.firstname = "Alfiah"
    alfi.middlename = "Khusnaeni"
    alfi.lastname = "Azzahra"

    alfi.sayHello("Alfiah")
    alfi.run()

    val fullname = alfi.getFullName()
    println(fullname)
}