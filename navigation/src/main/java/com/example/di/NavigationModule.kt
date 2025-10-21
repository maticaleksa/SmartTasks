package com.example.di



import androidx.navigation.NavController
import com.example.navigation.NavigationManager
import com.example.navigation.Navigator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.hilt.android.scopes.ActivityRetainedScoped

@Module
@InstallIn(ActivityRetainedComponent::class)
object NavigationModule {

    @Provides
    @ActivityRetainedScoped
    fun provideNavigationManager(): NavigationManager = NavigationManager()

    @Provides
    @ActivityRetainedScoped
    fun provideNavigator(manager: NavigationManager): Navigator = manager
}
