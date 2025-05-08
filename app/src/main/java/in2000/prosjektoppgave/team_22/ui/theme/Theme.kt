package in2000.prosjektoppgave.team_22.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.font.FontFamily
import in2000.prosjektoppgave.team_22.R


// Definer GoogleFont.Provider først
val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs // Sertifikatene fra resources
)

// Definer GoogleFont uten provider først
val roboto = GoogleFont("Roboto")

// Nå kan du lage Font med fontProvider
val robotoFontFamily = FontFamily(
    Font(googleFont = roboto, fontProvider = provider) // Passer på at fontProvider er spesifisert
)

// Sett standard font
val customFontFamily = robotoFontFamily // Bruk som standard font i temaet

private val DarkColorScheme = darkColorScheme(
    primary = Grey, //Main color
    secondary = GreyForButton, //Used for buttons
    tertiary = Tertiary,
    onBackground = TextDark, //Used for text
    surface = BottomBarGrey, //Used for the BottomAppBar
    background = ComponentColor, //Used for the components on top of mapscreen
    onPrimaryContainer = InfoTextDark,
    inverseSurface = HyperlinkDark,
    surfaceBright = Warning
    )
// Egne farger fra Figma
private val LightColorScheme = lightColorScheme(
    primary = Primary, //Main color
    secondary = Secondary, //Used for buttons
    tertiary = Tertiary, //The really orange color
    onBackground = TextLight, //Used for text
    surface = BottomBarLight, //Used for the BottomAppBar
    background = TextDark,  //Used for the components on top of mapscreen
    onPrimaryContainer = InfoText,
    inverseSurface = Hyperlink,
    surfaceBright = Warning

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)


@Composable
fun Team_22Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = {
            CompositionLocalProvider(
                LocalTextSelectionColors provides TextSelectionColors(
                    handleColor = Color.Transparent, // Makes Text Selection Handlers invisible
                    backgroundColor = Color.Transparent //
                )
            ) {
                content()
            }
        }
    )
}