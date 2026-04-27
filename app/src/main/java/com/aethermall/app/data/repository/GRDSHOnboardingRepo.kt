package com.aethermall.app.data.repository

import com.aethermall.app.data.datastore.GRDSHOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class GRDSHOnboardingRepo(
    private val grdshOnboardingStoreManager: GRDSHOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return grdshOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            grdshOnboardingStoreManager.setOnboardedState(state)
        }
    }
}