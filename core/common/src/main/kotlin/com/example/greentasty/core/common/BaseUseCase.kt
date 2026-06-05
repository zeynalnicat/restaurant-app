package com.example.greentasty.core.common

abstract class BaseUseCase<in P, out R> {
    suspend operator fun invoke(params: P): R = execute(params)
    protected abstract suspend fun execute(params: P): R
}

//if you have no params, feel free to use Unit