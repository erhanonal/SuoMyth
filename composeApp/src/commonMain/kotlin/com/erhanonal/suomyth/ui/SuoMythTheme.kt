package com.erhanonal.suomyth.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF88C5FF),              // Bright Nordic blue
    onPrimary = Color(0xFF003258),            // Dark blue for text on primary
    primaryContainer = Color(0xFF004A77),     // Darker blue container
    onPrimaryContainer = Color(0xFFD1E4FF),   // Light blue text

    secondary = Color(0xFFFFB3AB),            // Warm coral
    onSecondary = Color(0xFF561E19),          // Dark red-brown
    secondaryContainer = Color(0xFF73332D),   // Medium container
    onSecondaryContainer = Color(0xFFFFDAD6), // Light peach

    tertiary = Color(0xFFD4C4FF),            // Soft purple
    onTertiary = Color(0xFF3A2A5C),          // Dark purple
    tertiaryContainer = Color(0xFF514174),    // Medium purple
    onTertiaryContainer = Color(0xFFF0E8FF), // Very light purple

    error = Color(0xFFFFB4AB),               // Soft red
    onError = Color(0xFF690005),             // Dark red
    errorContainer = Color(0xFF93000A),      // Dark red container
    onErrorContainer = Color(0xFFFFDAD6),    // Light pink

    background = Color(0xFF0F1419),          // Very dark blue-gray
    onBackground = Color(0xFFE6E1E5),        // Light gray
    surface = Color(0xFF1A1C1E),             // Dark surface
    onSurface = Color(0xFFE6E1E5),           // Light text
    surfaceVariant = Color(0xFF43474E),      // Medium surface
    onSurfaceVariant = Color(0xFFC3C7CF),    // Medium text

    outline = Color(0xFF8D9199),             // Border color
    outlineVariant = Color(0xFF43474E),      // Subtle borders

    surfaceContainer = Color(0xFF211F26),    // Container surface
    surfaceContainerHigh = Color(0xFF2B2930), // Elevated container
    surfaceContainerHighest = Color(0xFF36343B) // Highest elevation
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0061A4),              // Deep Nordic blue
    onPrimary = Color(0xFFFFFFFF),            // White text
    primaryContainer = Color(0xFFD1E4FF),     // Light blue container
    onPrimaryContainer = Color(0xFF001D36),   // Very dark blue

    secondary = Color(0xFF8C4A42),            // Warm terracotta
    onSecondary = Color(0xFFFFFFFF),          // White text
    secondaryContainer = Color(0xFFFFDAD6),   // Light peach container
    onSecondaryContainer = Color(0xFF3A0906), // Very dark red

    tertiary = Color(0xFF6750A4),            // Rich purple
    onTertiary = Color(0xFFFFFFFF),          // White text
    tertiaryContainer = Color(0xFFEADDFF),   // Light purple container
    onTertiaryContainer = Color(0xFF21005D), // Very dark purple

    error = Color(0xFFBA1A1A),               // Standard error red
    onError = Color(0xFFFFFFFF),             // White text
    errorContainer = Color(0xFFFFDAD6),      // Light red container
    onErrorContainer = Color(0xFF410002),    // Very dark red

    background = Color(0xFFFEFBFF),          // Pure white with slight warmth
    onBackground = Color(0xFF1C1B1F),        // Near black
    surface = Color(0xFFFEFBFF),             // Same as background
    onSurface = Color(0xFF1C1B1F),           // Near black
    surfaceVariant = Color(0xFFE7E0EC),      // Light gray
    onSurfaceVariant = Color(0xFF49454F),    // Medium gray

    outline = Color(0xFF79747E),             // Medium border
    outlineVariant = Color(0xFFCAC4D0),      // Light border

    surfaceContainer = Color(0xFFF3EDF7),    // Container surface
    surfaceContainerHigh = Color(0xFFECE6F0), // Elevated container  
    surfaceContainerHighest = Color(0xFFE6E0E9) // Highest elevation
)

@Composable
fun SuoMythTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
