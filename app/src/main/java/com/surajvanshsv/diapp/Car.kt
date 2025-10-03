package com.surajvanshsv.diapp

import javax.inject.Inject


// Dependent on engine class
class Car  {
    // dependencies is passed outside the class
    // car depends on engine and hilt handles injecting it

    lateinit var  engine : Engine


    // method injection : hilt will inject the engine instance into this method

    @Inject
    fun installEngine(engine : Engine ){
        this.engine = engine
    }

    fun drive ( ){
        println(engine.start())
    }
}