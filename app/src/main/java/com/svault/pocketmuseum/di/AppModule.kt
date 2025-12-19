package com.svault.pocketmuseum.di

import androidx.room.Room
import com.svault.pocketmuseum.data.local.PocketMuseumDatabase
import com.svault.pocketmuseum.data.repository.CollectionRepository
import com.svault.pocketmuseum.presentation.viewmodel.CollectionViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Database
    single {
        Room.databaseBuilder(
            androidContext(),
            PocketMuseumDatabase::class.java,
            "pocket_museum_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    // DAO
    single { get<PocketMuseumDatabase>().collectionDao() }

    // Repository
    single { CollectionRepository(get()) }

    // ViewModel
    viewModel { CollectionViewModel(get()) }
}
