package com.example.translator.di

import android.app.Application
import com.example.translator.MainActivity
import dagger.BindsInstance
import dagger.Component

@ApplicationScope
@Component(modules = [DataModule::class, ViewModelModule::class, DomainModule::class])
interface ApplicationComponent {
    fun inject(activity: MainActivity)
    @Component.Factory
    interface Factory {
        fun create(
            @BindsInstance application: Application
        ): ApplicationComponent
    }
}