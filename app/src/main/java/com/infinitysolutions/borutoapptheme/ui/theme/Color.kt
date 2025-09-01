package com.infinitysolutions.borutoapptheme.ui.theme

import androidx.compose.material.Colors
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val lightGray = Color(0xFFD8D8D8)
val darkGray = Color(0xFF2A2A2A)

// ✅ Material3 extensions
val ColorScheme.welcomeScreenBackgroundColor: Color
    get() = background

val ColorScheme.titleColor: Color
    get() = onBackground

val ColorScheme.descriptionColor: Color
    get() = onBackground.copy(alpha = 0.7f)

val ColorScheme.activeIndicatorColor: Color
    get() = primary   // or secondary if you want variation

val ColorScheme.inactiveIndicatorColor: Color
    get() = onBackground.copy(alpha = 0.3f)


val Colors.topAppBarContentColor: Color
    @Composable
    get() = if (isLight) Color.White else Color.LightGray

val Colors.topAppBarBackGroundColor: Color
    @Composable
    get() = if (isLight) Purple80 else Color.Black
