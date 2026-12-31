package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.i18n.AppLanguage

val LoraFontFamily = FontFamily(
    Font(R.font.lora, FontWeight.Normal),
    Font(R.font.lora, FontWeight.Medium),
    Font(R.font.lora, FontWeight.SemiBold),
    Font(R.font.lora, FontWeight.Bold)
)

val PlusJakartaSansFontFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val HindSiliguriFontFamily = FontFamily(
    Font(R.font.hind_siliguri, FontWeight.Normal),
    Font(R.font.hind_siliguri, FontWeight.Medium),
    Font(R.font.hind_siliguri, FontWeight.SemiBold),
    Font(R.font.hind_siliguri, FontWeight.Bold)
)

val NotoSerifBengaliFontFamily = FontFamily(
    Font(R.font.noto_serif_bengali, FontWeight.Normal),
    Font(R.font.noto_serif_bengali, FontWeight.Medium),
    Font(R.font.noto_serif_bengali, FontWeight.SemiBold),
    Font(R.font.noto_serif_bengali, FontWeight.Bold)
)

val VazirmatnFontFamily = FontFamily(
    Font(R.font.vazirmatn, FontWeight.Normal),
    Font(R.font.vazirmatn, FontWeight.Medium),
    Font(R.font.vazirmatn, FontWeight.SemiBold),
    Font(R.font.vazirmatn, FontWeight.Bold)
)

val AmiriFontFamily = FontFamily(
    Font(R.font.amiri, FontWeight.Normal),
    Font(R.font.amiri, FontWeight.Medium),
    Font(R.font.amiri, FontWeight.SemiBold),
    Font(R.font.amiri, FontWeight.Bold)
)

val NotoNastaliqUrduFontFamily = FontFamily(
    Font(R.font.noto_nastaliq_urdu, FontWeight.Normal),
    Font(R.font.noto_nastaliq_urdu, FontWeight.Medium),
    Font(R.font.noto_nastaliq_urdu, FontWeight.SemiBold),
    Font(R.font.noto_nastaliq_urdu, FontWeight.Bold)
)

val HindFontFamily = FontFamily(
    Font(R.font.hind, FontWeight.Normal),
    Font(R.font.hind, FontWeight.Medium),
    Font(R.font.hind, FontWeight.SemiBold),
    Font(R.font.hind, FontWeight.Bold)
)

val HindMaduraiFontFamily = FontFamily(
    Font(R.font.hind_madurai, FontWeight.Normal),
    Font(R.font.hind_madurai, FontWeight.Medium),
    Font(R.font.hind_madurai, FontWeight.SemiBold),
    Font(R.font.hind_madurai, FontWeight.Bold)
)

private fun buildMizanTypography(
    displayFont: FontFamily,
    bodyFont: FontFamily,
    lineHeightBoost: Float = 1f
): Typography = Typography(
    displaySmall = TextStyle(
        fontFamily = displayFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
        lineHeight = (40 * lineHeightBoost).sp,
        letterSpacing = if (lineHeightBoost > 1f) 0.sp else (-0.25).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = displayFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 26.sp,
        lineHeight = (34 * lineHeightBoost).sp
    ),
    headlineSmall = TextStyle(
        fontFamily = displayFont,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = (30 * lineHeightBoost).sp
    ),
    titleLarge = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 19.sp,
        lineHeight = (26 * lineHeightBoost).sp
    ),
    titleMedium = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = (23 * lineHeightBoost).sp,
        letterSpacing = if (lineHeightBoost > 1f) 0.sp else 0.1.sp
    ),
    titleSmall = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = (20 * lineHeightBoost).sp
    ),
    bodyLarge = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = (24 * lineHeightBoost).sp,
        letterSpacing = if (lineHeightBoost > 1f) 0.sp else 0.1.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = (21 * lineHeightBoost).sp,
        letterSpacing = if (lineHeightBoost > 1f) 0.sp else 0.15.sp
    ),
    bodySmall = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = (18 * lineHeightBoost).sp,
        letterSpacing = if (lineHeightBoost > 1f) 0.sp else 0.2.sp
    ),
    labelLarge = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = (20 * lineHeightBoost).sp,
        letterSpacing = if (lineHeightBoost > 1f) 0.sp else 0.1.sp
    ),
    labelMedium = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = (16 * lineHeightBoost).sp,
        letterSpacing = if (lineHeightBoost > 1f) 0.sp else 0.3.sp
    ),
    labelSmall = TextStyle(
        fontFamily = bodyFont,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = (14 * lineHeightBoost).sp,
        letterSpacing = if (lineHeightBoost > 1f) 0.sp else 0.4.sp
    )
)

val MizanTypography: Typography = buildMizanTypography(LoraFontFamily, PlusJakartaSansFontFamily)

fun typographyForLanguage(language: AppLanguage): Typography = when (language) {
    AppLanguage.BN -> buildMizanTypography(NotoSerifBengaliFontFamily, HindSiliguriFontFamily, 1.12f)
    AppLanguage.AR, AppLanguage.FA, AppLanguage.PS -> buildMizanTypography(AmiriFontFamily, VazirmatnFontFamily, 1.14f)
    AppLanguage.UR -> buildMizanTypography(NotoNastaliqUrduFontFamily, VazirmatnFontFamily, 1.24f)
    AppLanguage.HI -> buildMizanTypography(HindFontFamily, HindFontFamily, 1.1f)
    AppLanguage.TA -> buildMizanTypography(HindMaduraiFontFamily, HindMaduraiFontFamily, 1.12f)
    else -> MizanTypography
}
