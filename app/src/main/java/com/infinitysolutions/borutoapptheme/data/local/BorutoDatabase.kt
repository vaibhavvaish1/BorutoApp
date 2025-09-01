package com.infinitysolutions.borutoapptheme.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.infinitysolutions.borutoapptheme.data.local.dao.HeroDao
import com.infinitysolutions.borutoapptheme.data.local.dao.HeroRemoteKeysDao
import com.infinitysolutions.borutoapptheme.domain.modal.Hero
import com.infinitysolutions.borutoapptheme.domain.modal.HeroRemoteKeys

@Database(entities = [Hero::class, HeroRemoteKeys::class], version = 1)
@TypeConverters(DatabaseConverter::class)
abstract class BorutoDatabase : RoomDatabase() {

    abstract fun heroDao() : HeroDao

    abstract  fun heroRemoteKeysDao() : HeroRemoteKeysDao


}