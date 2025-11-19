package app

import data.SmartPhone

fun main(){
    val smartPhone = SmartPhone("Samsung A15", "Android")

    println(smartPhone.toString())
    println(smartPhone.hashCode())
}
