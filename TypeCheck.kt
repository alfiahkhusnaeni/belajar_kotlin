package app

import data.HandPhone
import data.Laptop

//Print function dab pengeceken
fun printObject(any: Any) {
    if (any is Laptop) {
        println("Laptop with name ${any.name}")
    }   else if (any is HandPhone) {
        println("HandPhone with name ${any.name}")
    }   else {
        println(any)
    }
}

//pengecekan dengan when
fun printObjectWithWhen(any: Any) {
    when (any) {
        is Laptop -> println("Laptop with name ${any.name}")
        is HandPhone -> println("HandPhone with name ${any.name}")
        else -> println(any)
    }
}