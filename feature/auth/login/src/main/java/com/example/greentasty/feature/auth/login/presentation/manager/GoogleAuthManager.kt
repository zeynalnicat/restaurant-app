package com.example.greentasty.feature.auth.login.presentation.manager

import android.content.Context
import android.content.Intent
import com.example.greentasty.core.common.constants.Strings
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import org.koin.core.annotation.Single

@Single
class GoogleAuthManager(
    private val context: Context
) {

    private val googleSignInClient by lazy {
        val options =
            GoogleSignInOptions.Builder(
                GoogleSignInOptions.DEFAULT_SIGN_IN
            )
                .requestIdToken(
                    context.getString(
                        Strings.client_id
                    )
                )
                .requestEmail()
                .build()

        GoogleSignIn.getClient(
            context,
            options
        )
    }

    fun getSignInIntent(): Intent {
        return googleSignInClient.signInIntent
    }

    fun signOut(onComplete: () -> Unit = {}) {
        googleSignInClient.signOut().addOnCompleteListener {
            onComplete()
        }
    }
}