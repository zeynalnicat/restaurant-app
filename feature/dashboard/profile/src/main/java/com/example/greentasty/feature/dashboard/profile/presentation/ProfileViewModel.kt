package com.example.greentasty.feature.dashboard.profile.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.dashboard.profile.domain.model.LanguageType
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.usecase.ChangePasswordUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.ChangeThemeModeUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.GetCurrentThemeUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.GetProfileUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.GetSelectedLanguageUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.SaveAccountInfoUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.SetLanguageUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.SignOutUseCase
import com.example.validation.util.PasswordValidator
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ProfileViewModel(
    private val getProfileUseCase: GetProfileUseCase,
    private val changePasswordUseCase: ChangePasswordUseCase,
    private val saveAccountInfoUseCase: SaveAccountInfoUseCase,
    private val setLanguageUseCase: SetLanguageUseCase,
    private val getSelectedLanguageUseCase: GetSelectedLanguageUseCase,
    private val getCurrentThemeUseCase: GetCurrentThemeUseCase,
    private val setThemeModeUseCase: ChangeThemeModeUseCase,
    private val signOutUseCase: SignOutUseCase
) :
    BaseViewModel<ProfileContract.State, ProfileContract.Intent, ProfileContract.Effect>(
        ProfileContract.State()
    ) {


    override suspend fun handleIntent(intent: ProfileContract.Intent) {
        when (intent) {
            is ProfileContract.Intent.ConfirmPasswordChanged -> setState {
                val updatedConfirm = intent.password

                copy(
                    confirmPassword = updatedConfirm,
                    errorMessage = "".ui(),
                    confirmPasswordStatus = PasswordValidator.validateConfirmPassword(
                        password = newPassword,
                        confirmPassword = updatedConfirm
                    )
                )
            }

            is ProfileContract.Intent.NewPasswordChanged -> setState {
                val updatedPassword = intent.password

                copy(
                    newPassword = updatedPassword,
                    errorMessage = "".ui(),
                    passwordRules = PasswordValidator.validate(updatedPassword),
                    confirmPasswordStatus = PasswordValidator.validateConfirmPassword(
                        password = updatedPassword,
                        confirmPassword = confirmPassword
                    )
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

            ProfileContract.Intent.SaveProfile -> {
                saveAccountDetail()
            }

            ProfileContract.Intent.SignOut -> {
                signOut()
            }

            ProfileContract.Intent.GetProfile -> {
                getProfile()
                setState {
                    copy(
                        newFirstName = profile.firstName,
                        newLastName = profile.lastName,
                    )
                }
            }

            is ProfileContract.Intent.ChangeProfileImg -> {
                setState { copy(newProfileUri = intent.profileUri) }
            }

            is ProfileContract.Intent.OldPasswordChanged -> {
                setState { copy(oldPassword = intent.password) }
            }

            is ProfileContract.Intent.LanguageChanged -> {
                setState { copy(selectedLanguage = intent.language) }
                setLanguage(intent.language)
            }

            is ProfileContract.Intent.ChangeThemeMode -> {
                setState {
                    copy(themeMode = intent.themeMode)
                }
                changeTheme()
            }

            ProfileContract.Intent.GetSelectedLanguage -> {
                getSelectedLanguage()
            }

            ProfileContract.Intent.GetSelectedTheme -> {

                getSelectedTheme()

            }
            is ProfileContract.Intent.ChangeEmail -> {
                setState { copy(newEmail = intent.email) }
            }
            is ProfileContract.Intent.ChangeCode -> {
                setState { copy(code = intent.code) }
            }

        }
    }


    private suspend fun getProfile() {
        if (currentState.profile != ProfileModel.EMPTY) return
        showLoading()
        getProfileUseCase(Unit).onSuccess {
            setState { copy(profile = it, isLoading = false) }
        }

        hideLoading()
    }

    private suspend fun savePassword() {
        if (currentState.newPassword != currentState.confirmPassword) {
            setState { copy(errorMessage = AppErrors.passwordNotMatch) }
            return
        }

        showLoading()
        changePasswordUseCase(
            ChangePasswordUseCase.Params(
                currentState.oldPassword,
                currentState.newPassword,
                currentState.confirmPassword
            )
        ).onSuccess {
            showSuccess(Strings.profile_update_success.ui())
            setState { copy(oldPassword = "", newPassword = "", confirmPassword = "") }
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private suspend fun saveAccountDetail() {

        setState {
            copy(
                firstNameError = if (newFirstName.isBlank()) AppErrors.FIRST_NAME_FIELD_ERROR else "".ui(),
                lastNameError = if (newLastName.isBlank()) AppErrors.LAST_NAME_FIELD_ERROR else "".ui()
            )
        }

        if (
            currentState.firstNameError.isNotBlank() ||
            currentState.lastNameError.isNotBlank()
        ) return

        showLoading()
        saveAccountInfoUseCase(
            SaveAccountInfoUseCase.Params(
                currentState.newFirstName.ifEmpty { currentState.profile.firstName },
                currentState.newLastName.ifEmpty { currentState.profile.lastName },
                currentState.newProfileUri
            )
        ).onSuccess {
            showSuccess(Strings.profile_update_success.ui())
            setState {
                copy(
                    profile = profile.copy(

                        firstName = currentState.newFirstName.ifEmpty { profile.firstName },
                        lastName = currentState.newLastName.ifEmpty { profile.lastName },
                        profileUri = currentState.newProfileUri ?: profile.profileUri
                    )
                )
            }
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }

        hideLoading()


    }

    private suspend fun signOut() {
        showLoading()
        signOutUseCase(Unit).onSuccess {
            sendEffect(ProfileContract.Effect.NavigateToLogin)
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private suspend fun getSelectedLanguage() {
        getSelectedLanguageUseCase(Unit).onSuccess { languageCode ->
            setState {
                copy(
                    selectedLanguage = LanguageType.entries.find { it.abb == languageCode }
                        ?: LanguageType.ENGLISH
                )
            }
        }
    }

    private suspend fun getSelectedTheme() {
        getCurrentThemeUseCase(Unit).onSuccess {
            setState { copy(themeMode = it) }
        }
    }


    private suspend fun setLanguage(languageType: LanguageType) {
        setLanguageUseCase(SetLanguageUseCase.Params(languageType))
    }

    private suspend fun changeTheme() {
        setThemeModeUseCase(ChangeThemeModeUseCase.Params(currentState.themeMode))
    }


}