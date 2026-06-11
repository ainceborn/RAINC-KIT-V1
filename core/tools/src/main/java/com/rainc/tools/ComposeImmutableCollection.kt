@file:Suppress("NOTHING_TO_INLINE")

package com.rainc.tools

import android.os.Parcelable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.saveable.Saver
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue

@Immutable
@Parcelize
class ComposeImmutableList<out T>(private val internalList: @RawValue List<T>) : List<T> by internalList, Parcelable {
    companion object {
        fun <T> Saver(): Saver<ComposeImmutableList<T>, List<T>> = Saver(
            save = { list -> list.internalList },
            restore = { list -> ComposeImmutableList(list) }
        )
    }

    @IgnoredOnParcel
    private val hashCode = internalList.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ComposeImmutableList<*>) return false

        if (internalList === other.internalList) return true
        if (hashCode == other.hashCode && other.internalList.size == internalList.size) return true

        return false
    }

    override fun hashCode(): Int {
        return hashCode
    }
}

@Immutable
@Parcelize
class ComposeImmutableSet<out T>( private val internalSet: @RawValue Set<T>) : Set<T> by internalSet, Parcelable {
    @IgnoredOnParcel
    private val hashCode = internalSet.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ComposeImmutableSet<*>) return false

        if (internalSet === other.internalSet) return true
        if (hashCode == other.hashCode && other.internalSet.size == internalSet.size) return true

        return false
    }

    override fun hashCode(): Int = hashCode
}

inline fun <T> emptyImmutableList() = ComposeImmutableList(emptyList<T>())
inline fun <T> emptyImmutableSet() = ComposeImmutableSet(emptySet<T>())

inline fun <T> List<T>.toComposeImmutableList() = ComposeImmutableList(this)
inline fun <T> Set<T>.toComposeImmutableSet() = ComposeImmutableSet(this)
