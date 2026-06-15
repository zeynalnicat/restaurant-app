package com.example.greentasty.uikit.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController



class AuthGuardState(
    private val navController: NavHostController
) {
    var showSheet by mutableStateOf(false)
        private set

    fun requireAuth(isGuest: Boolean,action: () -> Unit,) {
        if (isGuest) {
            showSheet = true
        } else {
            action()
        }
    }

    fun toggleShowSheet(){
        showSheet = true
    }

    fun dismiss() {
        showSheet = false
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun AuthSheet() {
        val sheetState = rememberModalBottomSheetState(
            skipPartiallyExpanded = true
        )

        if (showSheet) {
            AuthRequiredBottomSheet(
                sheetState = sheetState,
                onDismiss = { dismiss() },
                onLoginClick = {
                    dismiss()
                    navController.navigate(AppRoute.Login)
                },
                onRegisterClick = {
                    dismiss()
                    navController.navigate(AppRoute.Register)
                }
            )
        }
    }
}

@Composable
fun rememberAuthGuard(
    navController: NavHostController
): AuthGuardState {
    return remember(navController) {
        AuthGuardState(navController)
    }
}