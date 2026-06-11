package com.rainc.tools.di

import com.rainc.tools.ErrorMessageProvider
import com.rainc.tools.ResourceDelegate
import com.rainc.tools.impl.ContextResourceDelegate
import com.rainc.tools.impl.ErrorMessageProviderImpl
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.bind
import org.koin.dsl.module

val toolsModule = module {
    single { ContextResourceDelegate(androidContext()) } bind ResourceDelegate::class
    single { ErrorMessageProviderImpl(get()) } bind ErrorMessageProvider::class
}