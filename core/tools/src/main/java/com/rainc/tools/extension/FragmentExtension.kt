package com.rainc.tools.extension

import androidx.fragment.app.DialogFragment
import androidx.fragment.app.FragmentManager

inline fun DialogFragment.showSafe(manager: FragmentManager, tag: String?) {
    manager
        .beginTransaction()
        .setReorderingAllowed(true)
        .add(this, tag)
        .commitAllowingStateLoss()
}