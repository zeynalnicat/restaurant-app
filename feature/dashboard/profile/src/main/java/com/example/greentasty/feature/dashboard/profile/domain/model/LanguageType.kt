package com.example.greentasty.feature.dashboard.profile.domain.model

import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.constants.Drawables

enum class LanguageType(val abb: String, val title: UiText,val flag: Int) {
    ENGLISH("en", UiText.StringResource(Strings.common_language_english), Drawables.united_kingdom),
    RUSSIAN("ru", UiText.StringResource(Strings.common_language_russian), Drawables.russia),
    AZERBAIJANI("az", UiText.StringResource(Strings.common_language_azerbaijan), Drawables.azerbaijan)
}