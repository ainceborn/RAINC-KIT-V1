package com.rainc.tools.extension

import org.koin.core.component.KoinScopeComponent
import org.koin.core.component.createScope
import org.koin.core.component.getScopeOrNull

inline fun <T : KoinScopeComponent> T.getOrCreateScope() = getScopeOrNull() ?: createScope()