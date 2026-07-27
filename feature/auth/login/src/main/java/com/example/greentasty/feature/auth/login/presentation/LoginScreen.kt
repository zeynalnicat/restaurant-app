package com.example.greentasty.feature.auth.login.presentation


import AppRoute.*
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.feature.auth.login.presentation.manager.GoogleAuthManager
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException
import org.koin.compose.koinInject
import org.koin.androidx.compose.koinViewModel


@Composable
fun LoginScreen() {
    val viewModel = koinViewModel<LoginViewModel>()
    val googleAuthManager: GoogleAuthManager = koinInject()
    val navController = LocalNavigation.current.navController
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val googleLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
            account?.idToken?.let { token ->
                viewModel.onIntent(LoginContract.Intent.GoogleTokenReceived(token))
            }
        } catch (e: ApiException) {
            Log.e("LoginScreen", "Google sign in failed :${e.message.toString()}", e)
            viewModel.onIntent(LoginContract.Intent.GoogleLoginFailed("Google Sign In failed: ${e.statusCode}"))
        }
    }

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when (effect) {
                LoginContract.Effect.LoginError -> {}
                LoginContract.Effect.LoginSuccess -> {
                    navController.navigate(Home()) {
                        popUpTo(AppRoute.Login) { inclusive = true }
                    }
                }

                LoginContract.Effect.LaunchGoogleLogin -> {
                    googleAuthManager.signOut {
                        googleLauncher.launch(googleAuthManager.getSignInIntent())
                    }
                }

                is LoginContract.Effect.NavigateToVerifyEmail -> {
                    navController.navigate(VerifyEmail(effect.email, fromLogin = true)) {
                        popUpTo(AppRoute.Login) { inclusive = true }
                    }
                }
            }
        }
    }

    LoginContent(
        state = state,
        postIntent = viewModel::onIntent,
        navigateRegister = {
            navController.navigate(AppRoute.Register) {
                popUpTo(AppRoute.Login) { inclusive = true }
            }
        },
        navigateResetPassword = {
            navController.navigate(AppRoute.ResetPassword)
        }
    )
}