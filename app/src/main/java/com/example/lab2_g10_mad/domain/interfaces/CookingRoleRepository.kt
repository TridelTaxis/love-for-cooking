package com.example.lab2_g10_mad.domain.interfaces

import com.example.lab2_g10_mad.data.db.entity.CookingRoleEntity
import com.example.lab2_g10_mad.domain.model.CookingRole
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.Flow

interface CookingRoleRepository {
    fun getAllCookingRoles(): Flow<List<CookingRole>>

    fun getCookingRoleById(id: String): Flow<CookingRole?>

    suspend fun mockupData(data: List<CookingRoleEntity>): OperationResult<List<CookingRole>>
    suspend fun clearAll(): OperationResult<Boolean>

}