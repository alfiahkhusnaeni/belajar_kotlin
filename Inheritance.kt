package app

import data.Manager

import data.VicePresident

//Mengakses behavior parents
fun main() {
    val manager = Manager("Alfi")
    manager.sayHello("Ammar")

    val vicePresident = VicePresident ("Mae")
    vicePresident.sayHello("Lisya")
}