package com.surajvanshsv.diapp

import javax.inject.Inject


// Dependency
// @Inject : tells hilt how to create an instance of engine
class Engine @Inject constructor(){
    fun start() = "engine started "

}