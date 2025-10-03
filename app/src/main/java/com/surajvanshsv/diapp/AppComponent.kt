package com.surajvanshsv.diapp

import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [AppModule::class])
interface AppComponent {
// a component is like a bridge btw the modules(which provides dependencies) & the classes that need those dependencies .


    // this function tells dagger to inject dependencies into field of the car class
    fun inject(car : Car )




}
