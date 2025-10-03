package com.surajvanshsv.diapp

import javax.inject.Inject


// Dependent on engine class
class Car  {
    // dependencies is passed outside the class
    // car depends on engine and hilt handles injecting it

    // field injection : engine will be injected into field

    @Inject
    lateinit var  engine : Engine


    fun drive ( ){
        println(engine.start())
    }
}