package com.jnetai.digitallegacy.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.jnetai.digitallegacy.data.Converters

@Entity(tableName = "assets")
@TypeConverters(Converters::class)
data class DigitalAsset(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val category: AssetCategory,
    val description: String = "",
    val accessInfo: String = "",  // How to access (encrypted)
    val beneficiary: String = "",
    val notes: String = "",
    val priority: Priority = Priority.MEDIUM,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

enum class AssetCategory(val label: String) {
    FINANCIAL("Financial Accounts"),
    SOCIAL("Social Media"),
    EMAIL("Email Accounts"),
    CLOUD("Cloud Storage"),
    CRYPTO("Cryptocurrency"),
    SUBSCRIPTION("Subscriptions"),
    INSURANCE("Insurance"),
    LEGAL("Legal Documents"),
    OTHER("Other")
}

enum class Priority(val label: String) {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High"),
    CRITICAL("Critical")
}

@Entity(tableName = "beneficiaries")
data class Beneficiary(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val relationship: String,
    val contactInfo: String = "",
    val notes: String = ""
)

@Entity(tableName = "instructions")
data class FinalInstruction(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val content: String,
    val category: InstructionCategory = InstructionCategory.GENERAL,
    val completed: Boolean = false
)

enum class InstructionCategory(val label: String) {
    GENERAL("General"),
    FUNERAL("Funeral Wishes"),
    LEGAL("Legal Instructions"),
    FINANCIAL("Financial Instructions"),
    PERSONAL("Personal Messages"),
    DIGITAL("Digital Instructions")
}