package com.vanshika.quotecomposeapp.di

import com.vanshika.quotecomposeapp.data.QuoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule{
    @Provides
    @Singleton
    fun provideQuoteRepository() : QuoteRepository{
        return QuoteRepository()
    }
}
