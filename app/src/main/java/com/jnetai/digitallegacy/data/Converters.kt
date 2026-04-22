package com.jnetai.digitallegacy.data

import androidx.room.TypeConverter
import com.jnetai.digitallegacy.model.AssetCategory
import com.jnetai.digitallegacy.model.Priority
import com.jnetai.digitallegacy.model.InstructionCategory

class Converters {
    @TypeConverter
    fun fromAssetCategory(cat: AssetCategory): String = cat.name
    @TypeConverter
    fun toAssetCategory(v: String): AssetCategory = AssetCategory.valueOf(v)
    @TypeConverter
    fun fromPriority(p: Priority): String = p.name
    @TypeConverter
    fun toPriority(v: String): Priority = Priority.valueOf(v)
    @TypeConverter
    fun fromInstructionCategory(c: InstructionCategory): String = c.name
    @TypeConverter
    fun toInstructionCategory(v: String): InstructionCategory = InstructionCategory.valueOf(v)
}