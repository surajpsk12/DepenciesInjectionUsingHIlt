package com.surajvanshsv.diapp
fun main(){

//    val engine = Engine()
//
//    // dependency is injected here
//    val car = Car(engine)
//    car.drive()

// Hilt / dagger generates the DAgger app component class at compile time

    val appComponent : AppComponent = DaggerAppComponent.create()

    // retrive the car instance

    val car = Car()

    // inject depenecies into cars field
    appComponent.inject(car)


    //use the car
    car.drive()




}
