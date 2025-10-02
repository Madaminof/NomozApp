package com.example.nomozapp.View.Components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.nomozapp.ui.theme.Purple80
import com.example.nomozapp.ui.theme.PurpleGrey80


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetSaxarIftor(
    showSheet: Boolean,
    selectedType: String?, // "saharlik" yoki "iftorlik"
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    if (showSheet && selectedType != null) {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = sheetState,
            containerColor = Purple80
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 🌙 Sarlavha
                Text(
                    text = if (selectedType == "saharlik") "🌙 Saharlik duosi"
                    else "🌙 Iftorlik duosi",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimary // ✅ asosiy rang
                )

                // Duo matni
                Text(
                    text = if (selectedType == "saharlik") {
                        "Navvaytu an asuma sovma shahri romazona minal fajri ilal mag‘ribi, xolisan lillahi ta’ala. Allohu Akbar!"
                    } else {
                        "Allohumma laka sumtu va bika amantu va ‘alayka tavakkaltu va ‘ala rizqika aftartu, fag‘firli ya g‘offaruma qoddamtu va ma axxortu. AMIYN!"
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimary // ✅ kontrast rang
                )

                // Ma’nosi
                Text(
                    text = if (selectedType == "saharlik") {
                        "📖 Ma’nosi:\nRamazon oyining ro‘zasini subhdan to kun botgunga qadar tutmoqni niyat qildim. Xolis Alloh uchun. Alloh Buyukdir!"
                    } else {
                        "📖 Ma’nosi:\nEy Alloh, ushbu ro‘zamni Sen uchun tutdim va Senga iymon keltirdim va Senga tavakkal qildim va bergan rizqing bilan iftor qildim. Ey gunohlarni afv qiluvchi Zot, mening avvalgi va keyingi gunohlarimni mag‘firat qilgin."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimary.copy(0.5f) // ✅ yumshoq rang
                )

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PurpleGrey80, // ✅ tugma foni
                        contentColor = MaterialTheme.colorScheme.onPrimary // ✅ tugma ichidagi matn
                    )
                ) {
                    Text("Yopish")
                }
            }
        }
    }
}
