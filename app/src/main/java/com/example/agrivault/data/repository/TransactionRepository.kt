package com.example.agrivault.data.repository

import com.example.agrivault.data.AgriculturalCategory
import com.example.agrivault.data.AgriculturalCategoryDao
import com.example.agrivault.data.TransactionDao
import com.example.agrivault.data.TransactionEntity
import kotlinx.coroutines.flow.Flow

class TransactionRepository(
    private val transactionDao: TransactionDao,
    private val agriculturalCategoryDao: AgriculturalCategoryDao
) {
    fun getAllTransactions(): Flow<List<TransactionEntity>> {
        return transactionDao.getAllTransactions()
    }

    fun getTransactionsByCategory(categoryId: Int): Flow<List<TransactionEntity>> {
        return transactionDao.getTransactionsByCategory(categoryId)
    }

    suspend fun insertTransaction(transaction: TransactionEntity) {
        transactionDao.insertTransaction(transaction)
    }

    suspend fun updateTransaction(transaction: TransactionEntity) {
        transactionDao.updateTransaction(transaction)
    }

    suspend fun deleteTransaction(transaction: TransactionEntity) {
        transactionDao.deleteTransaction(transaction)
    }

    fun getAllCategories(): Flow<List<AgriculturalCategory>> {
        return agriculturalCategoryDao.getAllCategories()
    }

    suspend fun insertCategory(category: AgriculturalCategory) {
        agriculturalCategoryDao.insertCategory(category)
    }
}
