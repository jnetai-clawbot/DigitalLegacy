package com.jnetai.digitallegacy.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.jnetai.digitallegacy.model.DigitalAsset
import com.jnetai.digitallegacy.model.Beneficiary
import com.jnetai.digitallegacy.model.FinalInstruction

@Database(entities = [DigitalAsset::class, Beneficiary::class, FinalInstruction::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class LegacyDatabase : RoomDatabase() {
    abstract fun dao(): LegacyDao
    companion object {
        @Volatile private var INSTANCE: LegacyDatabase? = null
        fun getInstance(context: Context): LegacyDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(context, LegacyDatabase::class.java, "digital_legacy.db")
                .fallbackToDestructiveMigration().build().also { INSTANCE = it }
        }
    }
}