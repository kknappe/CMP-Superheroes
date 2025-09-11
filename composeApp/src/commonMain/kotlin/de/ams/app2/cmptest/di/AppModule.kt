package de.ams.app2.cmptest.di

import de.ams.app2.cmptest.screen.details.DetailsViewModel
import de.ams.app2.cmptest.screen.start.StartViewModel
import de.ams.app2.cmptest.tracking.TrackingStub
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun appModule() =
    module {
        viewModelOf(::StartViewModel)
        viewModelOf(::DetailsViewModel)

        factoryOf(::TrackingStub)
    }
