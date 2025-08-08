package com.example.yogamanagementappmvvm.di

import com.example.yogamanagementappmvvm.data.remote.FirebaseAppDatabase
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.InstallIn
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    @Singleton
    fun provideFirebaseFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideFirebaseAppDatabase(
        firestore: FirebaseFirestore
    ): FirebaseAppDatabase {
        return FirebaseAppDatabase(firestore)
    }
}
