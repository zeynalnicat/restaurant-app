package com.example.greentasty.feature.dashboard.profile.presentation

import com.example.greentasty.core.common.BaseViewModel
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.dashboard.profile.domain.usecase.ChangePasswordUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.GetProfileUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.SaveAccountInfoUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ProfileViewModel(
    private val getProfileUseCase: GetProfileUseCase,
    private val changePasswordUseCase: ChangePasswordUseCase,
    private val saveAccountInfoUseCase: SaveAccountInfoUseCase
) :
    BaseViewModel<ProfileContract.State, ProfileContract.Intent, ProfileContract.Effect>(
        ProfileContract.State()
    ) {

    override suspend fun handleIntent(intent: ProfileContract.Intent) {
        when (intent) {
            is ProfileContract.Intent.ConfirmPasswordChanged -> setState {
                copy(
                    confirmPassword = intent.password,
                    errorMessage = ""
                )
            }

            is ProfileContract.Intent.NewPasswordChanged -> setState {
                copy(
                    newPassword = intent.password,
                    errorMessage = ""
                )
            }

            ProfileContract.Intent.SavePassword -> {

                savePassword()
            }

            is ProfileContract.Intent.FirstNameChanged -> {
                setState { copy(newFirstName = intent.firstName) }
            }

            is ProfileContract.Intent.LastNameChanged -> {
                setState { copy(newLastName = intent.lastName) }
            }

            ProfileContract.Intent.SaveProfile -> {}
            ProfileContract.Intent.SignOut -> {}
            ProfileContract.Intent.GetProfile -> {
                getProfile()
            }
        }
    }


    private suspend fun getProfile(){
        showLoading()
        getProfileUseCase(Unit).onSuccess {
            setState { copy(profile = it, isLoading = false) }
        }.onFailure {
            setState { copy(isLoading = false) }
        }
        hideLoading()
    }

    private fun savePassword() {

        if (currentState.newPassword != currentState.confirmPassword) {
            setState { copy(errorMessage = AppErrors.passwordNotMatch) }
        } else {
            viewModelScope.launch {
                changePasswordUseCase(ChangePasswordUseCase.Params(currentState.newPassword))
            }
        }
    }
}