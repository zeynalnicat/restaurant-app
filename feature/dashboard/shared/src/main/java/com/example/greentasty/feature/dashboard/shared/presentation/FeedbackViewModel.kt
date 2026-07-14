package com.example.greentasty.feature.dashboard.shared.presentation

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.domain.usecase.GetReservationFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.GetReservationWaiterDetailsUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.SubmitAnonymousFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.SubmitFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.UpdateReservationFeedbackUseCase
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class FeedbackViewModel(
    private val submitFeedbackUseCase: SubmitFeedbackUseCase,
    private val getReservationFeedbackUseCase: GetReservationFeedbackUseCase,
    private val updateReservationFeedbackUseCase: UpdateReservationFeedbackUseCase,
    private val getFeedbackDetailsUseCase: GetReservationWaiterDetailsUseCase,
    private val submitAnonymousFeedbackUseCase: SubmitAnonymousFeedbackUseCase,
) : BaseViewModel<FeedbackContract.State, FeedbackContract.Intent, FeedbackContract.Effect>(
    FeedbackContract.State()
) {

    override suspend fun handleIntent(intent: FeedbackContract.Intent) {
        when (intent) {
            is FeedbackContract.Intent.FeedbackTypeChanged -> {
                setState { copy(selectedFeedbackTab = intent.type) }
            }

            is FeedbackContract.Intent.FeedbackCommentChanged -> {
                if (intent.aboutServiceQuality) {
                    setState { copy(serviceComment = intent.comment) }
                } else {
                    setState { copy(cuisineComment = intent.comment) }
                }
            }

            is FeedbackContract.Intent.RateQuality -> {
                setState {
                    copy(
                        selectedFeedbackTab = if (intent.aboutServiceQuality) FeedbackType.SERVICE_QUALITY else FeedbackType.CUISINE_EXPERIENCE,
                        serviceRating = if (intent.aboutServiceQuality) intent.rating else serviceRating,
                        cuisineRating = if (!intent.aboutServiceQuality) intent.rating else cuisineRating,
                    )
                }
            }

            is FeedbackContract.Intent.ReservationSelected -> {
                setState { copy(reservationId = intent.reservationId, isAnonymous = false) }
                getFeedbackWaiterDetails()
            }

            is FeedbackContract.Intent.GetReservationFeedback -> {
                setState {
                    copy(
                        reservationId = intent.reservationId,
                        isUpdateMode = true,
                        isAnonymous = false
                    )
                }
                getReservationFeedback()
            }

            is FeedbackContract.Intent.AnonymousFeedbackReceived -> {
                setState {
                    copy(
                        reservationId = intent.reservationId,
                        token = intent.token,
                        isAnonymous = true,
                        isUpdateMode = false
                    )
                }
                getFeedbackWaiterDetails()
            }

            FeedbackContract.Intent.SubmitFeedback -> {
                if (currentState.isAnonymous) {
                    submitAnonymousFeedback()
                } else {
                    submitFeedback()
                }
            }

            FeedbackContract.Intent.UpdateFeedback -> {
                updateFeedback()
            }

            FeedbackContract.Intent.ClearFeedback -> {
                setState {
                    copy(
                        reservationId = "",
                        token = null,
                        cuisineComment = "",
                        serviceComment = "",
                        selectedFeedbackTab = FeedbackType.SERVICE_QUALITY,
                        isUpdateMode = false,
                        isAnonymous = false,
                        suggestions = emptyList()
                    )
                }
            }

            is FeedbackContract.Intent.AcceptSuggestion -> {
                if (intent.aboutServiceQuality) {
                    setState { copy(serviceComment = intent.suggestion, suggestions = emptyList()) }
                } else {
                    setState { copy(cuisineComment = intent.suggestion, suggestions = emptyList()) }
                }
            }

            FeedbackContract.Intent.DismissSuggestion -> {
                setState { copy(suggestions = emptyList()) }
            }
        }
    }

    private suspend fun getFeedbackWaiterDetails() {
        showLoading()
        getFeedbackDetailsUseCase(
            params = GetReservationWaiterDetailsUseCase.Params(currentState.reservationId)
        ).onSuccess {
            setState { copy(waiterDetails = it) }
        }
        hideLoading()
    }

    private suspend fun submitFeedback() {
        showLoading()
        submitFeedbackUseCase(
            params = SubmitFeedbackUseCase.Params(createFeedbackRequest())
        ).onSuccess {
            handleSuccess(UiText.StringResource(Strings.reservation_submit_feedback_success))
        }.onFailure { throwable ->
            handleFeedbackFailure(throwable)
        }
        hideLoading()
    }

    private suspend fun submitAnonymousFeedback() {
        val token = currentState.token ?: return
        showLoading()
        submitAnonymousFeedbackUseCase(
            params = SubmitAnonymousFeedbackUseCase.Params(
                currentState.reservationId,
                token,
                createFeedbackRequest()
            )
        ).onSuccess {
            handleSuccess(UiText.StringResource(Strings.reservation_submit_feedback_success))
        }.onFailure { throwable ->
            handleFeedbackFailure(throwable)
        }
        hideLoading()
    }

    private suspend fun updateFeedback() {
        showLoading()
        updateReservationFeedbackUseCase(
            params = UpdateReservationFeedbackUseCase.Params(createFeedbackRequest())
        ).onSuccess {
            handleSuccess(UiText.StringResource(Strings.reservation_update_feedback_success))
        }.onFailure { throwable ->
            handleFeedbackFailure(throwable)
        }
        hideLoading()
    }

    private suspend fun handleFeedbackFailure(throwable: Throwable) {
        val suggestions = (throwable as? AppException.HttpException)?.suggestions.orEmpty()
        if (suggestions.isNotEmpty()) {
            setState { copy(suggestions = suggestions) }
        } else {
            showError(throwable.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
    }

    private suspend fun getReservationFeedback() {
        showLoading()
        getReservationFeedbackUseCase(
            params = GetReservationFeedbackUseCase.Params(currentState.reservationId)
        ).onSuccess { feedbacks ->

            setState {
                copy(
                    serviceRating = feedbacks.serviceRating,
                    serviceComment = feedbacks.serviceComment,
                    cuisineRating = feedbacks.cuisineRating,
                    cuisineComment = feedbacks.cuisineComment,
                    waiterDetails = feedbacks.waiterDetails
                )
            }

        }
        hideLoading()
    }

    private fun createFeedbackRequest() = FeedbackRequestEntity(
        reservationId = currentState.reservationId,
        serviceRating = currentState.serviceRating,
        serviceComment = currentState.serviceComment,
        cuisineRating = currentState.cuisineRating,
        cuisineComment = currentState.cuisineComment
    )

    private suspend fun handleSuccess(uiText: UiText) {
        sendEffect(FeedbackContract.Effect.FeedbackSubmitted)
        showSuccess(uiText)
        setState {
            copy(
                reservationId = "",
                token = null,
                cuisineComment = "",
                serviceComment = "",
                selectedFeedbackTab = FeedbackType.SERVICE_QUALITY,
                isUpdateMode = false,
                suggestions = emptyList()
            )
        }
    }
}
