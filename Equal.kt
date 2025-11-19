package app

import data.Company

fun main() {
    val company1 = Company("Purbaya")
    val company2 = Company("Purbaba")

    println(company1 == company2)
    println(company1 == company1)
    println(company2 == company2)
}