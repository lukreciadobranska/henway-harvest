package com.bilqoho9.mumfiv.core.di

import android.content.Context
import com.bilqoho9.mumfiv.data.local.HarvestPreferences
import com.bilqoho9.mumfiv.data.repository.HarvestRepositoryImpl
import com.bilqoho9.mumfiv.data.sample.SampleData
import com.bilqoho9.mumfiv.domain.repository.HarvestRepository
import com.bilqoho9.mumfiv.domain.usecase.GenerateFieldUseCase
import com.bilqoho9.mumfiv.domain.usecase.ResolveBeatUseCase
import com.bilqoho9.mumfiv.domain.usecase.VerifyFieldSolvableUseCase

object ServiceLocator {

    private var repositoryRef: HarvestRepository? = null
    private var generateRef: GenerateFieldUseCase? = null
    private var resolveRef: ResolveBeatUseCase? = null
    private var factoryRef: AppViewModelFactory? = null

    val repository: HarvestRepository
        get() = requireNotNull(repositoryRef)

    val generateField: GenerateFieldUseCase
        get() = requireNotNull(generateRef)

    val resolveBeat: ResolveBeatUseCase
        get() = requireNotNull(resolveRef)

    val factory: AppViewModelFactory
        get() = requireNotNull(factoryRef)

    fun init(context: Context) {
        if (factoryRef != null) return
        val preferences = HarvestPreferences(context.applicationContext)
        repositoryRef = HarvestRepositoryImpl(preferences)
        generateRef = GenerateFieldUseCase(VerifyFieldSolvableUseCase(), SampleData.FALLBACK_FIELDS)
        resolveRef = ResolveBeatUseCase()
        factoryRef = AppViewModelFactory()
    }
}
