package com.example.yogamanagementappmvvm.di

import android.content.Context
import com.example.yogamanagementappmvvm.data.local.AppDatabase
import com.example.yogamanagementappmvvm.data.local.dao.YogaClassDao
import com.example.yogamanagementappmvvm.data.local.dao.YogaCourseDao
import com.example.yogamanagementappmvvm.data.remote.FirebaseAppDatabase
import com.example.yogamanagementappmvvm.data.repository.YogaRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideYogaCourseDao(appDatabase: AppDatabase): YogaCourseDao {
        return appDatabase.yogaCourseDao()
    }

    @Provides
    @Singleton
    fun provideYogaClassDao(appDatabase: AppDatabase): YogaClassDao {
        return appDatabase.yogaClassDao()
    }

    @Provides
    @Singleton
    fun provideYogaRepository(
        yogaCourseDao: YogaCourseDao,
        yogaClassDao: YogaClassDao,
        firebaseAppDatabase: FirebaseAppDatabase
    ): YogaRepository {
        return YogaRepository(
            courseDao = yogaCourseDao,
            classDao = yogaClassDao,
            firebaseDb = firebaseAppDatabase
        )
    }
}
