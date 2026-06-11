package com.rainc.compose.tools

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DataUsage
import androidx.compose.ui.graphics.vector.ImageVector
import com.rainc.compose.view.variant.VariantDataInterface

internal const val profilePreviewImageURL = "https://pbs.twimg.com/profile_images/1173232221555187712/eSd13mS6_400x400.jpg"

internal const val testImageURL =
    "https://i.pinimg.com/originals/6a/34/85/6a34852894f9713c8a5e601b83bb41b2.jpg"

internal const val testLogoImageURL = "https://phonoteka.org/uploads/posts/2021-07/1625752127_9-phonoteka-org-p-furri-arti-sobaki-krasivo-11.jpg"

internal const val testLongText = """
                In software engineering, SOLID is a mnemonic acronym for five design principles intended to make 
                object-oriented designs more understandable, flexible, and maintainable. 
                The principles are a subset of many principles promoted by American software engineer 
                and instructor Robert C. Martin,[1][2][3] first introduced in his 2000 paper 
                Design Principles and Design Patterns discussing software rot.[2][4]: 2–3 
            """

internal val variantData = object : VariantDataInterface {
    override fun getVariantIcon(): ImageVector {
        return Icons.Filled.DataUsage
    }

    override fun getVariantName(): Int {
        return android.R.string.unknownName
    }

    override fun getVariantDescription(): Int {
        return android.R.string.status_bar_notification_info_overflow
    }

}