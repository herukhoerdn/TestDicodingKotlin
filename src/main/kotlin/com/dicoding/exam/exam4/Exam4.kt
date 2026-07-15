package com.dicoding.exam.exam4

// TODO
open class Car(val brand: String, val year: Int) {
    open fun getCarInfo(): String {
        return "$brand keluaran tahun $year"
    }
}

// TODO
class ElectricCar(
    brand: String,
    year: Int,
    val batteryCapacity: Int
) : Car(brand, year) {

    override fun getCarInfo(): String {
        return "${super.getCarInfo()} dengan kapasitas baterai $batteryCapacity kWh"
    }
}
