package com.aistudyx.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aistudyx.app.R

object AistudyColors {
    val Ink = Color(0xFF090E1D)
    val Panel = Color(0xFF151E34)
    val Violet = Color(0xFF9B8CFF)
    val Cyan = Color(0xFF65D8E8)
    val Soft = Color(0xFFE9EDFF)
    val GradientTop = Color(0xFF0A1022)
    val GradientMid = Color(0xFF171638)
    val GradientBottom = Color(0xFF071C2B)
    val GlassFill = Color.White.copy(alpha = 0.075f)
    val GlassBorder = Color.White.copy(alpha = 0.13f)
    val OptionFill = Color.White.copy(alpha = 0.04f)
    val OptionBorder = Color.White.copy(alpha = 0.08f)
    val SuccessGreen = Color(0xFF83E5B1)
    val ErrorRose = Color(0xFFFF9DAD)
    val IncorrectCoral = Color(0xFFFFA4A4)
}

val SpaceGroteskFontFamily = FontFamily(
    Font(R.font.space_grotesk, FontWeight.Normal),
    Font(R.font.space_grotesk, FontWeight.SemiBold),
    Font(R.font.space_grotesk, FontWeight.Bold),
    Font(R.font.space_grotesk, FontWeight.Black)
)

val PlusJakartaSansFontFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

private val AistudyDarkColorScheme = darkColorScheme(
    primary = AistudyColors.Violet,
    onPrimary = Color.White,
    secondary = AistudyColors.Cyan,
    onSecondary = AistudyColors.Ink,
    background = AistudyColors.Ink,
    onBackground = AistudyColors.Soft,
    surface = AistudyColors.Panel,
    onSurface = AistudyColors.Soft,
    error = AistudyColors.ErrorRose,
    onError = AistudyColors.Ink
)

private val AistudyTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = SpaceGroteskFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 27.sp,
        lineHeight = 33.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = SpaceGroteskFontFamily,
        fontWeight = FontWeight.Black,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 2.sp
    ),
    titleMedium = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelLarge = TextStyle(
        fontFamily = SpaceGroteskFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp,
        letterSpacing = 0.8.sp
    ),
    labelMedium = TextStyle(
        fontFamily = SpaceGroteskFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        letterSpacing = 1.5.sp
    )
)

private val AistudyShapes = Shapes(
    small = RoundedCornerShape(13.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp)
)

@Composable
fun AistudyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AistudyDarkColorScheme,
        typography = AistudyTypography,
        shapes = AistudyShapes,
        content = content
    )
}
