package com.example.greentasty.feature.dashboard.shared.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestDetailEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.domain.usecase.GetReservationFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.GetReservationWaiterDetailsUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.SubmitAnonymousFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.SubmitFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.UpdateReservationFeedbackUseCase
import kotlinx.coroutines.launch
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
                        isAnonymous = false
                    )
                }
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
            params = SubmitFeedbackUseCase.Params(
                currentState.reservationId,
                createFeedbackRequest()
            )
        ).onSuccess {
            handleSuccess(UiText.StringResource(Strings.reservation_submit_feedback_success))
        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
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
        ).onSuccess { message ->
            val successMessage = message?.let { UiText.DynamicString(it) }
                ?: UiText.StringResource(Strings.reservation_submit_feedback_success)
            handleSuccess(successMessage)
        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private suspend fun updateFeedback() {
        showLoading()
        updateReservationFeedbackUseCase(
            params = UpdateReservationFeedbackUseCase.Params(
                currentState.reservationId,
                createFeedbackRequest()
            )
        ).onSuccess {
            handleSuccess(UiText.StringResource(Strings.reservation_update_feedback_success))
        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private suspend fun getReservationFeedback() {
        showLoading()
        getReservationFeedbackUseCase(
            params = GetReservationFeedbackUseCase.Params(currentState.reservationId)
        ).onSuccess { feedbacks ->
            feedbacks.forEach {
                when (it.type) {
                    FeedbackType.SERVICE_QUALITY -> setState {
                        copy(
                            serviceComment = it.comment,
                            serviceRating = it.rating,
                            waiterDetails = it.waiterDetails
                        )
                    }
                    FeedbackType.CUISINE_EXPERIENCE -> setState {
                        copy(
                            cuisineComment = it.comment,
                            cuisineRating = it.rating
                        )
                    }
                }
            }
        }
        hideLoading()
    }

    private fun createFeedbackRequest() = FeedbackRequestEntity(
        feedbacks = listOf(
            FeedbackRequestDetailEntity(
                type = FeedbackType.SERVICE_QUALITY,
                description = currentState.serviceComment,
                rating = currentState.serviceRating
            ),
            FeedbackRequestDetailEntity(
                type = FeedbackType.CUISINE_EXPERIENCE,
                description = currentState.cuisineComment,
                rating = currentState.cuisineRating
            ),
        )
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
                isUpdateMode = false
            )
        }
    }
}
