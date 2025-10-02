package com.example.nomozapp.di


import android.content.Context
import com.example.nomozapp.data.repository.hadisRepository.HadithRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HadithModule {

    @Provides
    @Singleton
    fun provideHadithRepository(@ApplicationContext context: Context): HadithRepository {
        return HadithRepository(context)
    }
}
