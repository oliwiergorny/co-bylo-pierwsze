package pl.merito.gorny.cobylopierwsze.ui.motyw

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Tlo = Color(0xFFF3F9FF)
private val Granat = Color(0xFF042C53)
private val Niebieski = Color(0xFF185FA5)
private val JasnyNiebieski = Color(0xFFD6E8FA)

val Zolty = Color(0xFFFAC775)
val Mietowy = Color(0xFF9FE1CB)
val Koralowy = Color(0xFFF5C4B3)

/** Karty na listach dostają te kolory na zmianę. */
fun kolorKarty(numer: Int): Color = listOf(Zolty, Mietowy, Koralowy).let { it[numer % it.size] }

private val Kolory = lightColorScheme(
    primary = Niebieski,
    onPrimary = Color.White,
    primaryContainer = JasnyNiebieski,
    onPrimaryContainer = Granat,
    secondaryContainer = JasnyNiebieski,
    onSecondaryContainer = Granat,
    background = Tlo,
    onBackground = Granat,
    surface = Color.White,
    onSurface = Granat,
    surfaceVariant = JasnyNiebieski,
    onSurfaceVariant = Color(0xFF34557A),
    surfaceContainerHigh = Color.White,
    surfaceContainerHighest = JasnyNiebieski,
    outline = Color(0xFF5E7E9E),
)

private val Ksztalty = Shapes(
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
)

private val Napisy = Typography().run {
    copy(
        headlineMedium = headlineMedium.copy(fontWeight = FontWeight.Bold),
        titleLarge = titleLarge.copy(fontWeight = FontWeight.Bold),
        titleMedium = titleMedium.copy(fontSize = 19.sp, lineHeight = 25.sp, fontWeight = FontWeight.SemiBold),
        bodyLarge = bodyLarge.copy(fontSize = 18.sp, lineHeight = 25.sp),
        bodyMedium = bodyMedium.copy(fontSize = 16.sp, lineHeight = 22.sp),
        labelLarge = labelLarge.copy(fontSize = 17.sp, lineHeight = 22.sp, fontWeight = FontWeight.SemiBold),
    )
}

/** Zawsze jasny i bez kolorów z tapety. */
@Composable
fun Motyw(tresc: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Kolory, shapes = Ksztalty, typography = Napisy, content = tresc)
}
