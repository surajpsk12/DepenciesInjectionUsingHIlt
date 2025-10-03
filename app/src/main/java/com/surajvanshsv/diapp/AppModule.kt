package com.surajvanshsv.diapp

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


// Hilt Module : define how dependencies are provided

@Module // marked the class as a module for dependencies provisioning
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides // tells hilt how to provide an objects
    @Singleton
    fun provideEngine() : Engine {
        return Engine() // single instance of engine
    }


    @Provides
    @Singleton
    fun provideCar(engine: Engine) : Car {
        return Car(engine)
    }

}