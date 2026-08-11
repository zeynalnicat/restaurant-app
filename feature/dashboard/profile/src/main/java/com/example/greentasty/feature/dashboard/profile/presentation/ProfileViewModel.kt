package com.example.greentasty.feature.dashboard.profile.presentation

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.profile.domain.model.LanguageType
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.usecase.ChangePasswordUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.ChangeThemeModeUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.GetCurrentThemeUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.GetProfileFromLocalUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.GetProfileUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.GetSelectedLanguageUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.RemoveProfileFromLocalUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.RequestEmailChangeUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.SaveAccountInfoUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.SaveProfileLocallyUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.SetLanguageUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.SignOutUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.UpdateProfileLocallyUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.UpdateWaiterUsernameUseCase
import com.example.greentasty.feature.dashboard.profile.domain.usecase.VerifyEmailChangeUseCase
import com.example.validation.util.FieldValidator
import com.example.validation.util.PasswordValidator
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import kotlin.time.Duration.Companion.milliseconds


@KoinViewModel
class ProfileViewModel(
    private val getProfileUseCase: GetProfileUseCase,
    private val changePasswordUseCase: ChangePasswordUseCase,
    private val saveAccountInfoUseCase: SaveAccountInfoUseCase,
    private val setLanguageUseCase: SetLanguageUseCase,
    private val getSelectedLanguageUseCase: GetSelectedLanguageUseCase,
    private val getCurrentThemeUseCase: GetCurrentThemeUseCase,
    private val setThemeModeUseCase: ChangeThemeModeUseCase,
    private val requestEmailChangeUseCase: RequestEmailChangeUseCase,
    private val verifyEmailChangeUseCase: VerifyEmailChangeUseCase,
    private val signOutUseCase: SignOutUseCase,
    private val saveProfileLocallyUseCase: SaveProfileLocallyUseCase,
    private val getProfileFromLocalUseCase: GetProfileFromLocalUseCase,
    private val updateProfileLocallyUseCase: UpdateProfileLocallyUseCase,
    private val removeProfileFromLocalUseCase: RemoveProfileFromLocalUseCase,
    private val updateWaiterUsernameUseCase: UpdateWaiterUsernameUseCase,
    private val sessionManager: SessionManager
) :
    BaseViewModel<ProfileContract.State, ProfileContract.Intent, ProfileContract.Effect>(
        ProfileContract.State()
    ) {

    private var timerJob: Job? = null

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
                getProfileFromLocal()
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
                setState {
                    copy(
                        newEmail = intent.email,
                        changeEmailError = FieldValidator.validateEmail(intent.email)
                    )
                }
            }

            is ProfileContract.Intent.ChangeCode -> {
                if (
                    intent.code.length <= 6
                ) {
                    setState { copy(code = intent.code) }
                }

            }

            is ProfileContract.Intent.EnterStep -> {
                setState { copy(step = intent.step) }
            }

            ProfileContract.Intent.RequestEmailChange -> {
                requestChangeEmail()
            }

            ProfileContract.Intent.SubmitEmailChange -> {
                verifyEmailChange()
            }


        }
    }


    private suspend fun getProfileFromLocal() {
        getProfileFromLocalUseCase(Unit).onSuccess { flow ->

            val firstValue = flow.first()

            if (firstValue == null) {
                getProfile()
                return@onSuccess
            }

            flow.collect { profile ->
                setState {
                    copy(
                        profile = profile ?: ProfileModel.EMPTY,
                        newFirstName = profile?.firstName ?: "",
                        newLastName = profile?.lastName ?: ""
                    )
                }
            }
        }.onFailure {
            getProfile()
        }
    }


    private suspend fun getProfile() {
        if (currentState.profile != ProfileModel.EMPTY) return
        showLoading()
        getProfileUseCase(Unit).fold(
            onSuccess = { profile ->
                saveProfileLocallyUseCase(SaveProfileLocallyUseCase.Params(profile))
                setState { copy(profile = profile, isLoading = false) }
            },
            onFailure = {
                setState { copy(isLoading = false) }
            }
        )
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
        ).fold(
            onSuccess = {
                showSuccess(Strings.profile_update_success.ui())
                setState { copy(oldPassword = "", newPassword = "", confirmPassword = "") }
            },
            onFailure = {
                showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
            }
        )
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
        ).fold(
            onSuccess = {

                showSuccess(Strings.profile_update_success.ui())

                val newFirst = currentState.newFirstName.ifEmpty { currentState.profile.firstName }
                val newLast = currentState.newLastName.ifEmpty { currentState.profile.lastName }

                if (currentState.newProfileUri != null) {
                    setState {
                        copy(
                            profile = ProfileModel.EMPTY
                        )
                    }
                    getProfile()
                    syncWaiterUsernameIfNeeded(newFirst, newLast)
                    return@fold
                }


                updateProfileLocallyUseCase(
                    UpdateProfileLocallyUseCase.Params(
                        currentState.profile.copy(
                            firstName = newFirst,
                            lastName = newLast,
                            profileUri = currentState.profile.profileUri
                        )
                    )
                )

                setState {
                    copy(
                        profile = profile.copy(
                            firstName = newFirst,
                            lastName = newLast,
                            profileUri = currentState.newProfileUri ?: profile.profileUri
                        )
                    )
                }

                syncWaiterUsernameIfNeeded(newFirst, newLast)
            },
            onFailure = {
                showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
            }
        )

        hideLoading()


    }

    private suspend fun syncWaiterUsernameIfNeeded(firstName: String, lastName: String) {
        val role = sessionManager.session.first().role
        if (role == AuthenticationRole.WAITER) {
            updateWaiterUsernameUseCase(
                UpdateWaiterUsernameUseCase.Params(
                    username = "$firstName $lastName".trim()
                )
            )
        }
    }

    private suspend fun signOut() {
        showLoading()
        signOutUseCase(Unit).fold(
            onSuccess = {
                removeProfileFromLocalUseCase(RemoveProfileFromLocalUseCase.Params(currentState.profile))
                sendEffect(ProfileContract.Effect.NavigateToLogin)
            },
            onFailure = {
                showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
            }
        )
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

    private suspend fun requestChangeEmail() {
        if (currentState.changeEmailError != null || currentState.newEmail.isBlank()) return
        showLoading()
        requestEmailChangeUseCase(RequestEmailChangeUseCase.Params(currentState.newEmail)).onSuccess {
            setState {
                copy(
                    step = ChangeEmailStep.EnterCode,
                    resendAfterSeconds = it.resendAfterSeconds
                )
            }

            setTimerForResend(it.resendAfterSeconds)
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private fun setTimerForResend(secondsFromBackend: Int) {
        timerJob?.cancel()

        setState {
            copy(resendAfterSeconds = secondsFromBackend)
        }

        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000.milliseconds)
                val shouldContinue = currentState.resendAfterSeconds > 0

                if (!shouldContinue) {
                    break
                }

                setState {
                    val newValue = resendAfterSeconds - 1
                    copy(resendAfterSeconds = newValue)
                }
            }
        }
    }

    private suspend fun verifyEmailChange() {
        showLoading()
        verifyEmailChangeUseCase(
            VerifyEmailChangeUseCase.Params(
                currentState.newEmail,
                currentState.code
            )
        ).fold(
            onSuccess = {
                showSuccess(UiText.StringResource(Strings.profile_email_change_success))
                signOut()
            },
            onFailure = {
                showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
            }
        )
        hideLoading()

    }


}