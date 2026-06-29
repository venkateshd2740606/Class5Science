package com.class5science.di

import android.content.Context
import androidx.room.Room
import com.class5science.data.local.database.Class5ScienceDatabase
import com.class5science.data.local.database.dao.AchievementDao
import com.class5science.data.local.database.dao.ChallengeDao
import com.class5science.data.local.database.dao.EconomyDao
import com.class5science.data.local.database.dao.GameDao
import com.class5science.data.local.database.dao.ProfileDao
import com.class5science.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class5ScienceDatabase =
        Room.databaseBuilder(context, Class5ScienceDatabase::class.java, "class5science.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class5ScienceDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class5ScienceDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class5ScienceDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class5ScienceDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class5ScienceDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class5ScienceDatabase): ProfileDao = db.profileDao()
}
