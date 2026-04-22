package com.jnetai.digitallegacy.data

import androidx.room.*
import com.jnetai.digitallegacy.model.DigitalAsset
import com.jnetai.digitallegacy.model.Beneficiary
import com.jnetai.digitallegacy.model.FinalInstruction

@Dao
interface LegacyDao {
    // Assets
    @Query("SELECT * FROM assets ORDER BY updatedAt DESC")
    suspend fun getAllAssets(): List<DigitalAsset>
    @Query("SELECT * FROM assets WHERE category = :cat")
    suspend fun getAssetsByCategory(cat: String): List<DigitalAsset>
    @Insert suspend fun insertAsset(asset: DigitalAsset): Long
    @Update suspend fun updateAsset(asset: DigitalAsset)
    @Delete suspend fun deleteAsset(asset: DigitalAsset)

    // Beneficiaries
    @Query("SELECT * FROM beneficiaries ORDER BY name")
    suspend fun getAllBeneficiaries(): List<Beneficiary>
    @Insert suspend fun insertBeneficiary(b: Beneficiary): Long
    @Update suspend fun updateBeneficiary(b: Beneficiary)
    @Delete suspend fun deleteBeneficiary(b: Beneficiary)

    // Instructions
    @Query("SELECT * FROM instructions ORDER BY id")
    suspend fun getAllInstructions(): List<FinalInstruction>
    @Insert suspend fun insertInstruction(i: FinalInstruction): Long
    @Update suspend fun updateInstruction(i: FinalInstruction)
    @Delete suspend fun deleteInstruction(i: FinalInstruction)
}