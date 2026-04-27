package com.aethermall.app.di

import com.aethermall.app.ui.viewmodel.ATHLAppViewModel
import com.aethermall.app.ui.viewmodel.ATHLCartViewModel
import com.aethermall.app.ui.viewmodel.ATHLCheckoutViewModel
import com.aethermall.app.ui.viewmodel.GRDSHOnboardingVM
import com.aethermall.app.ui.viewmodel.ATHLOrderViewModel
import com.aethermall.app.ui.viewmodel.ATHLDetailsViewModel
import com.aethermall.app.ui.viewmodel.ATHLViewModel
import com.aethermall.app.ui.viewmodel.GRDSHSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        ATHLAppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        GRDSHSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        GRDSHOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ATHLViewModel(
            athlRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ATHLDetailsViewModel(
            athlRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ATHLCheckoutViewModel(
            cartRepository = get(),
            athlRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        ATHLCartViewModel(
            cartRepository = get(),
            athlRepository = get(),
        )
    }

    viewModel {
        ATHLOrderViewModel(
            orderRepository = get(),
        )
    }
}