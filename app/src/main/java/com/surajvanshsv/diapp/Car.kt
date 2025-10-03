package com.surajvanshsv.diapp

import javax.inject.Inject


// Dependent on engine class
class Car @Inject constructor(private val engine : Engine) {
    // dependencies is passed outside the class
    // car depends on engine and hilt handles injecting it
    fun drive ( ){
        println(engine.start())
    }
}