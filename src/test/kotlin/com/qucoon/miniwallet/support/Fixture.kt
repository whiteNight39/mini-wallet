package com.qucoon.miniwallet.support

import org.mockito.Mockito.mock

/**
 * Builds a service with every constructor dependency replaced by a Mockito mock,
 * so a test needs no database. Get a mock back with dependency(...) to tell it what to return.
 */
class Fixture<T>(type: Class<T>, real: List<Any> = emptyList()) {
    private val constructor = type.declaredConstructors.single { !it.isSynthetic }
    private val mocks = constructor.parameterTypes.associateWith { t -> real.firstOrNull { t.isInstance(it) } ?: mock(t) }
    val service: T = type.cast(constructor.newInstance(*constructor.parameterTypes.map { mocks[it] }.toTypedArray()))
    fun <D> dependency(type: Class<D>): D = type.cast(mocks.getValue(type))
}
